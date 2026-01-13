package com.example.pertemuan9_topsis;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pertemuan9_topsis.db.DatabaseHelper;
import com.example.pertemuan9_topsis.model.Alternatif;
import com.example.pertemuan9_topsis.model.Kriteria;

import java.util.ArrayList;
import java.util.HashMap;

public class InputNilaiActivity  extends AppCompatActivity {

    LinearLayout layoutNilai;
    Button btnSave;
    DatabaseHelper dbHelper;
    SQLiteDatabase db;

    Alternatif alternatif;
    ArrayList<Kriteria> kriteriaList = new ArrayList<>();
    HashMap<Integer, EditText> nilaiInputs = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input_nilai);

        layoutNilai = findViewById(R.id.layoutNilai);
        btnSave = findViewById(R.id.btnSaveNilai);

        dbHelper = new DatabaseHelper(this);
        db = dbHelper.getWritableDatabase();

        int alternatifId = getIntent().getIntExtra("ALTERNATIF_ID", -1);
        String alternatifNama = getIntent().getStringExtra("ALTERNATIF_NAMA");
        alternatif = new Alternatif(alternatifId, alternatifNama);

        loadKriteria();
        loadExistingValues();

        btnSave.setOnClickListener(v -> saveValues());
    }

    private void loadKriteria() {
        Cursor cursor = db.rawQuery("SELECT * FROM kriteria", null);
        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String nama = cursor.getString(1);
            double bobot = cursor.getDouble(2);
            String tipe = cursor.getString(3);
            Kriteria kriteria = new Kriteria(id, nama, bobot, tipe);
            kriteriaList.add(kriteria);

            // Generate input field
            View itemView =
                    LayoutInflater.from(this).inflate(R.layout.item_input_nilai, layoutNilai, false);
            TextView txtKriteria = itemView.findViewById(R.id.txtKriteria);
            EditText edtNilai = itemView.findViewById(R.id.edtNilai);

            txtKriteria.setText(nama + " (" + tipe + ")");
            layoutNilai.addView(itemView);

            nilaiInputs.put(id, edtNilai);
        }
        cursor.close();
    }

    private void loadExistingValues() {
        Cursor cursor = db.rawQuery("SELECT * FROM nilai_alternatif WHERE id_alternatif = ?", new String[]{String.valueOf(alternatif.id)});
        while (cursor.moveToNext()) {
            int idKriteria = cursor.getInt(2);
            double nilai = cursor.getDouble(3);

            if (nilaiInputs.containsKey(idKriteria)) {
                nilaiInputs.get(idKriteria).setText(String.valueOf(nilai));
            }
        }
        cursor.close();
    }

    private void saveValues() {
        for (Kriteria kriteria : kriteriaList) {
            EditText inputField = nilaiInputs.get(kriteria.id);
            if (inputField != null) {
                String nilaiStr = inputField.getText().toString();
                if (!nilaiStr.isEmpty()) {
                    double nilai = Double.parseDouble(nilaiStr);

                    ContentValues values = new ContentValues();
                    values.put("id_alternatif", alternatif.id);
                    values.put("id_kriteria", kriteria.id);
                    values.put("nilai", nilai);

                    int rowsAffected = db.update("nilai_alternatif", values, "id_alternatif = ? AND id_kriteria = ?",
                    new String[]{String.valueOf(alternatif.id),
                            String.valueOf(kriteria.id)});

                    if (rowsAffected == 0) {
                        db.insert("nilai_alternatif", null, values);
                    }
                }
            }
        }
        Toast.makeText(this, "Nilai berhasil disimpan",
                Toast.LENGTH_SHORT).show();
        finish();
    }
}

