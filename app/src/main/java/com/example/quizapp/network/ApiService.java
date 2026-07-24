package com.example.quizapp.network;

import android.content.Context;
import android.os.AsyncTask;
import android.widget.Toast;
import com.example.quizapp.models.Question;
import com.example.quizapp.utils.QuestionParser;
import org.json.*;
import java.io.*;
import java.net.*;
import java.util.*;

public class ApiService {
    public interface QuestionCallback {
        void onResult(List<Question> questions);
    }

    public static void fetchQuestions(Context context, QuestionCallback callback) {
        new AsyncTask<Void, Void, List<Question>>() {
            @Override
            protected List<Question> doInBackground(Void... voids) {
                try {
                    URL url = new URL("https://opentdb.com/api.php?amount=10&type=multiple");
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("GET");
                    BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    StringBuilder result = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        result.append(line);
                    }
                    return QuestionParser.parse(result.toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }

            @Override
            protected void onPostExecute(List<Question> result) {
                if (result != null) callback.onResult(result);
                else Toast.makeText(context, "Gagal mengambil soal.", Toast.LENGTH_SHORT).show();
            }
        }.execute();
    }
}
