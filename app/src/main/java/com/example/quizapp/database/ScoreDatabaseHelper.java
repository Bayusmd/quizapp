package com.example.quizapp.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ScoreDatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "quiz_score.db";
    private static final int DB_VERSION = 1;

    public ScoreDatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Membuat tabel scores dengan kolom id, score, dan timestamp
        db.execSQL("CREATE TABLE scores (id INTEGER PRIMARY KEY AUTOINCREMENT, score INTEGER, timestamp TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Upgrade database dengan menghapus tabel lama lalu membuat ulang
        db.execSQL("DROP TABLE IF EXISTS scores");
        onCreate(db);
    }

    // Method untuk memasukkan skor baru dengan timestamp sekarang (milidetik)
    public void insertScore(int score) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("score", score);
        values.put("timestamp", String.valueOf(System.currentTimeMillis()));
        db.insert("scores", null, values);
    }

    // Mengambil semua skor dan mengubah format timestamp menjadi tanggal & waktu yang mudah dibaca
    public List<String> getAllScores() {
        List<String> scores = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM scores ORDER BY id DESC", null);

        // Format tanggal & waktu, misal: 09/06/2025 14:30:55
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault());

        while (cursor.moveToNext()) {
            int score = cursor.getInt(cursor.getColumnIndexOrThrow("score"));
            String timeMillisStr = cursor.getString(cursor.getColumnIndexOrThrow("timestamp"));

            // Convert dari string milidetik ke long
            long timeMillis = Long.parseLong(timeMillisStr);

            // Format timestamp ke tanggal & waktu
            String formattedTime = sdf.format(new Date(timeMillis));

            scores.add("Score: " + score + " | Time: " + formattedTime);
        }
        cursor.close();
        return scores;
    }
}
