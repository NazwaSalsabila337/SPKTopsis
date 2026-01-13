package com.example.pertemuan9_topsis.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "topsis.db";
    public static final int DB_VERSION = 2;
    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tabel Kriteria
        db.execSQL("CREATE TABLE kriteria (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nama TEXT," +
                "bobot REAL," +
                "tipe TEXT)");

        // Tabel Alternatif
        db.execSQL("CREATE TABLE alternatif (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nama TEXT)");

        // Tabel Nilai Alternatif
        db.execSQL("CREATE TABLE nilai_alternatif (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "id_alternatif INTEGER," +
                "id_kriteria INTEGER," +
                "nilai REAL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS kriteria");
        db.execSQL("DROP TABLE IF EXISTS alternatif");
        db.execSQL("DROP TABLE IF EXISTS nilai_alternatif");
        onCreate(db);
    }
}
