package com.example.pertemuan9_topsis;

import android.app.AlertDialog;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.pertemuan9_topsis.KriteriaAdapter;
import com.example.pertemuan9_topsis.db.DatabaseHelper;
import com.example.pertemuan9_topsis.model.Kriteria;
import java.util.ArrayList;

public class KriteriaActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    KriteriaAdapter adapter;
    ArrayList<Kriteria> kriteriaList = new ArrayList<>();
    DatabaseHelper dbHelper;
    SQLiteDatabase db;
    Button btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kriteria);

        recyclerView = findViewById(R.id.recyclerViewKriteria);
        btnAdd = findViewById(R.id.btnAddKriteria);

        dbHelper = new DatabaseHelper(this);
        db = dbHelper.getWritableDatabase();

        adapter = new KriteriaAdapter(this, kriteriaList, this::showEditDialog,
                this::deleteKriteria);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> showInputDialog(null));

        loadData();
    }

    private void loadData() {
        kriteriaList.clear();
        Cursor cursor = db.rawQuery("SELECT * FROM kriteria", null);
        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String nama = cursor.getString(1);
            double bobot = cursor.getDouble(2);
            String tipe = cursor.getString(3);
            kriteriaList.add(new Kriteria(id, nama, bobot, tipe));
        }
        cursor.close();
        adapter.notifyDataSetChanged();
    }

    private void showInputDialog(Kriteria editItem) {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_kriteria, null);
        EditText edtNama = dialogView.findViewById(R.id.edtNama);
        EditText edtBobot = dialogView.findViewById(R.id.edtBobot);
        Spinner spinnerTipe = dialogView.findViewById(R.id.spinnerTipe);

        ArrayAdapter<CharSequence> tipeAdapter =
                ArrayAdapter.createFromResource(
                        this, R.array.kriteria_tipe, android.R.layout.simple_spinner_item);
        spinnerTipe.setAdapter(tipeAdapter);

        if (editItem != null) {
            edtNama.setText(editItem.nama);
            edtBobot.setText(String.valueOf(editItem.bobot));
            spinnerTipe.setSelection(editItem.tipe.equals("benefit") ? 0 : 1);
        }

        new AlertDialog.Builder(this)
                .setTitle(editItem == null ? "Tambah Kriteria" : "Edit Kriteria")
                .setView(dialogView)
                .setPositiveButton("Simpan", (dialog, which) -> {
                    String nama = edtNama.getText().toString();
                    double bobot = Double.parseDouble(edtBobot.getText().toString());
                    String tipe = spinnerTipe.getSelectedItem().toString().toLowerCase();

                    ContentValues values = new ContentValues();
                    values.put("nama", nama);
                    values.put("bobot", bobot);
                    values.put("tipe", tipe);

                    if (editItem == null) {
                        db.insert("kriteria", null, values);
                    } else {
                        db.update("kriteria", values, "id = ?", new
                                String[]{String.valueOf(editItem.id)});
                    }

                    loadData();
                })
                .setNegativeButton("Batal", null)
                .show();
    }

    private void showEditDialog(Kriteria kriteria) {
        showInputDialog(kriteria);
    }

    private void deleteKriteria(Kriteria kriteria) {
        new AlertDialog.Builder(this)
                .setTitle("Hapus Kriteria")
                .setMessage("Yakin ingin menghapus " + kriteria.nama + "?")
                .setPositiveButton("Hapus", (dialog, which) -> {
                    db.delete("kriteria", "id = ?", new
                            String[]{String.valueOf(kriteria.id)});
                    loadData();
                })
                .setNegativeButton("Batal", null)
                .show();
    }

}
