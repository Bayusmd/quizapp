package com.example.quizapp.activities;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.quizapp.R;
import com.example.quizapp.models.Question;
import com.example.quizapp.network.ApiService;
import com.example.quizapp.database.ScoreDatabaseHelper;

import java.util.*;

public class QuizActivity extends AppCompatActivity {
    TextView txtQuestionNumber, txtQuestion, txtScore, txtDifficulty, txtCategory;
    Button[] options = new Button[4];
    List<Question> questions;
    int index = 0, score = 0;
    ScoreDatabaseHelper db;
    Question currentQuestion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        txtQuestionNumber = findViewById(R.id.txtQuestionNumber); // Nomor soal
        txtQuestion = findViewById(R.id.txtQuestion);
        txtScore = findViewById(R.id.txtScore);
        txtDifficulty = findViewById(R.id.txtDifficulty);
        txtCategory = findViewById(R.id.txtCategory);

        options[0] = findViewById(R.id.btnOption1);
        options[1] = findViewById(R.id.btnOption2);
        options[2] = findViewById(R.id.btnOption3);
        options[3] = findViewById(R.id.btnOption4);

        db = new ScoreDatabaseHelper(this);

        ApiService.fetchQuestions(this, list -> {
            questions = list;
            showQuestion();
        });
    }

    void showQuestion() {
        if (index >= questions.size()) {
            db.insertScore(score);
            new AlertDialog.Builder(this)
                    .setTitle("Quiz Finish")
                    .setMessage("Your Final Score: " + score)
                    .setPositiveButton("OK", (dialog, which) -> finish())
                    .setCancelable(false)
                    .show();
            return;
        }

        currentQuestion = questions.get(index);

        // Tampilkan nomor soal sekarang
        txtQuestionNumber.setText("Question " + (index + 1) + " of " + questions.size());

        // Set konten pertanyaan, skor, tingkat kesulitan, dan kategori
        txtQuestion.setText(currentQuestion.getQuestion());
        txtScore.setText("Score: " + score);
        txtDifficulty.setText("Level: " + currentQuestion.getDifficulty());
        txtCategory.setText("Category: " + currentQuestion.getCategory());

        // Acak jawaban
        List<String> shuffledAnswers = new ArrayList<>(currentQuestion.getAllAnswers());
        Collections.shuffle(shuffledAnswers);

        for (int i = 0; i < 4; i++) {
            options[i].setText(shuffledAnswers.get(i));
            options[i].setOnClickListener(v -> checkAnswer(((Button) v).getText().toString()));
        }
    }

    void checkAnswer(String selectedAnswer) {
        boolean isCorrect = selectedAnswer.equals(currentQuestion.getCorrectAnswer());
        if (isCorrect) {
            score++;
        }

        String message = isCorrect
                ? "Congratulation, Your Answer Is Correct!"
                : "Your Answer Is Incorrect.\nThe Corret Answer Is:\n" + currentQuestion.getCorrectAnswer();

        new AlertDialog.Builder(this)
                .setTitle(isCorrect ? "✅ Correct!" : "❌ Incorrect!")
                .setMessage(message)
                .setPositiveButton("Next", (dialog, which) -> {
                    index++;
                    showQuestion();
                })
                .setCancelable(false)
                .show();
    }
}
