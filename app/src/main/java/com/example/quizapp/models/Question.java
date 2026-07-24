package com.example.quizapp.models;

import java.util.List;

public class Question {
    private String question;
    private String correctAnswer;
    private List<String> allAnswers;
    private String difficulty;
    private String category; // Tambahan

    public Question(String question, String correctAnswer, List<String> allAnswers, String difficulty, String category) {
        this.question = question;
        this.correctAnswer = correctAnswer;
        this.allAnswers = allAnswers;
        this.difficulty = difficulty;
        this.category = category;
    }

    public String getQuestion() { return question; }
    public String getCorrectAnswer() { return correctAnswer; }
    public List<String> getAllAnswers() { return allAnswers; }
    public String getDifficulty() { return difficulty; }
    public String getCategory() { return category; }
}
