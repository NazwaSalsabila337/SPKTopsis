package com.example.pertemuan9_topsis;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.pertemuan9_topsis.adapter.HasilAdapter;
import com.example.pertemuan9_topsis.db.DatabaseHelper;
import com.example.pertemuan9_topsis.model.Alternatif;
import com.example.pertemuan9_topsis.model.Kriteria;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public class HasilActivity  extends AppCompatActivity {

    RecyclerView recyclerView;
    HasilAdapter adapter;
    DatabaseHelper dbHelper;
    SQLiteDatabase db;

    ArrayList<Kriteria> kriteriaList = new ArrayList<>();
    ArrayList<Alternatif> alternatifList = new ArrayList<>();
    HashMap<Integer, Double> preferensiMap = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hasil);

        recyclerView = findViewById(R.id.recyclerViewHasil);
        dbHelper = new DatabaseHelper(this);
        db = dbHelper.getReadableDatabase();

        loadData();

        if (isDataValid()) {
            calculateTOPSIS();
            sortAlternatifByRanking();
            adapter = new HasilAdapter(this, alternatifList, preferensiMap);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapter);
        } else {
            Toast.makeText(this, "Pastikan semua alternatif memiliki nilai untuk setiap kriteria!", Toast.LENGTH_LONG).show();
        }
    }

    private void loadData() {
        // Load Kriteria
        kriteriaList.clear();
        Cursor cursorKriteria = db.rawQuery("SELECT * FROM kriteria", null);
        while (cursorKriteria.moveToNext()) {
            int id = cursorKriteria.getInt(0);
            String nama = cursorKriteria.getString(1);
            double bobot = cursorKriteria.getDouble(2);
            String tipe = cursorKriteria.getString(3);
            kriteriaList.add(new Kriteria(id, nama, bobot, tipe));
        }
        cursorKriteria.close();

        // Load Alternatif
        alternatifList.clear();
        Cursor cursorAlternatif = db.rawQuery("SELECT * FROM alternatif", null);
        while (cursorAlternatif.moveToNext()) {
            int id = cursorAlternatif.getInt(0);
            String nama = cursorAlternatif.getString(1);
            Alternatif alternatif = new Alternatif(id, nama);

            Cursor cursorNilai = db.rawQuery("SELECT * FROM nilai_alternatif WHERE id_alternatif = ?", new String[]{String.valueOf(id)});
            while (cursorNilai.moveToNext()) {
                int idKriteria = cursorNilai.getInt(2);
                double nilai = cursorNilai.getDouble(3);
                alternatif.setNilai(idKriteria, nilai);
            }
            cursorNilai.close();
            alternatifList.add(alternatif);
        }
        cursorAlternatif.close();
    }

    private boolean isDataValid() {
        for (Alternatif alt : alternatifList) {
            for (Kriteria kri : kriteriaList) {
                if (!alt.nilaiKriteria.containsKey(kri.id)) {
                    return false;
                }
            }
        }
        return true;
    }
    private void calculateTOPSIS() {
        int n = alternatifList.size();
        int m = kriteriaList.size();

        double[][] matrix = new double[n][m];
        for (int i = 0; i < n; i++) {
            Alternatif alt = alternatifList.get(i);
            for (int j = 0; j < m; j++) {
                matrix[i][j] = alt.getNilai(kriteriaList.get(j).id);
            }
        }

        double[][] normMatrix = new double[n][m];
        for (int j = 0; j < m; j++) {
            double sum = 0;
            for (int i = 0; i < n; i++) {
                sum += matrix[i][j] * matrix[i][j];
            }
            double sqrtSum = Math.sqrt(sum);
            for (int i = 0; i < n; i++) {
                normMatrix[i][j] = matrix[i][j] / sqrtSum;
            }
        }

        double[][] weightedMatrix = new double[n][m];
        for (int j = 0; j < m; j++) {
            double bobot = kriteriaList.get(j).bobot;
            for (int i = 0; i < n; i++) {
                weightedMatrix[i][j] = normMatrix[i][j] * bobot;
            }
        }

        double[] Aplus = new double[m];
        double[] Aminus = new double[m];
        for (int j = 0; j < m; j++) {
            ArrayList<Double> colValues = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                colValues.add(weightedMatrix[i][j]);
            }
            Aplus[j] = Collections.max(colValues);
            Aminus[j] = Collections.min(colValues);
        }

        double[] Dplus = new double[n];
        double[] Dminus = new double[n];

        for (int i = 0; i < n; i++) {
            double sumPlus = 0;
            double sumMinus = 0;
            for (int j = 0; j < m; j++) {
                sumPlus += Math.pow(weightedMatrix[i][j] - Aplus[j], 2);
                sumMinus += Math.pow(weightedMatrix[i][j] - Aminus[j], 2);
            }
            Dplus[i] = Math.sqrt(sumPlus);
            Dminus[i] = Math.sqrt(sumMinus);
        }

        for (int i = 0; i < n; i++) {
            double V = Dminus[i] / (Dplus[i] + Dminus[i]);
            preferensiMap.put(alternatifList.get(i).id, V);
        }
    }

    private void sortAlternatifByRanking() {
        alternatifList.sort((a1, a2) -> {
            double p1 = preferensiMap.getOrDefault(a1.id, 0.0);
            double p2 = preferensiMap.getOrDefault(a2.id, 0.0);
            return Double.compare(p2, p1);
        });
    }
}


