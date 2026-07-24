package com.example.quizapp.utils;

import com.example.quizapp.models.Question;
import org.json.*;
import java.util.*;

public class QuestionParser {
    public static List<Question> parse(String json) throws JSONException {
        List<Question> list = new ArrayList<>();
        JSONObject obj = new JSONObject(json);
        JSONArray arr = obj.getJSONArray("results");

        for (int i = 0; i < arr.length(); i++) {
            JSONObject q = arr.getJSONObject(i);
            String question = android.text.Html.fromHtml(q.getString("question")).toString();
            String correct = q.getString("correct_answer");

            JSONArray incorrect = q.getJSONArray("incorrect_answers");
            List<String> answers = new ArrayList<>();
            for (int j = 0; j < incorrect.length(); j++) {
                answers.add(incorrect.getString(j));
            }
            answers.add(correct);

            String difficulty = q.getString("difficulty");
            String category = q.getString("category");

            list.add(new Question(question, correct, answers, difficulty, category));
        }

        return list;
    }

}
