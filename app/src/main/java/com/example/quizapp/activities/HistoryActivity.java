package com.example.quizapp.activities;

import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.quizapp.R;
import com.example.quizapp.adapters.HistoryAdapter;
import com.example.quizapp.database.ScoreDatabaseHelper;
import java.util.*;

public class HistoryActivity extends AppCompatActivity {
    ListView listView;
    ScoreDatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);
        listView = findViewById(R.id.listView);
        db = new ScoreDatabaseHelper(this);
        List<String> allScores = db.getAllScores();
        listView.setAdapter(new HistoryAdapter(this, allScores));
    }
}
