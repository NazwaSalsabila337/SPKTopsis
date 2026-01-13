package com.example.pertemuan9_topsis;

import android.app.AlertDialog;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.pertemuan9_topsis.adapter.AlternatifAdapter;
import com.example.pertemuan9_topsis.db.DatabaseHelper;
import com.example.pertemuan9_topsis.model.Alternatif;

import java.util.ArrayList;

public class AlternatifActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    AlternatifAdapter adapter;
    ArrayList<Alternatif> alternatifList = new ArrayList<>();
    DatabaseHelper dbHelper;
    SQLiteDatabase db;
    Button btnAddAlternatif;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alternatif);
        recyclerView = findViewById(R.id.recyclerViewAlternatif);
        btnAddAlternatif = findViewById(R.id.btnAddAlternatif);

        dbHelper = new DatabaseHelper(this);
        db = dbHelper.getWritableDatabase();

        adapter = new AlternatifAdapter(this, alternatifList,
                this::showInputDialog,
                this::deleteAlternatif
        );

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnAddAlternatif.setOnClickListener(v -> showInputDialog(null));

        loadData();
    }

    private void loadData() {
        alternatifList.clear();
        Cursor cursor = db.rawQuery("SELECT * FROM alternatif", null);
        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String nama = cursor.getString(1);
            alternatifList.add(new Alternatif(id, nama));
        }
        cursor.close();
        adapter.notifyDataSetChanged();
    }

    private void showInputDialog(Alternatif editItem) {
        View dialogView =
                LayoutInflater.from(this).inflate(R.layout.dialog_alternatif, null);
        EditText edtNama = dialogView.findViewById(R.id.edtNamaAlternatif);

        if (editItem != null) {
            edtNama.setText(editItem.nama);
        }

        new AlertDialog.Builder(this)
                .setTitle(editItem == null ? "Tambah Alternatif" : "Edit Alternatif")
                .setView(dialogView)
                .setPositiveButton("Simpan", (dialog, which) -> {
                    String nama = edtNama.getText().toString();
                    ContentValues values = new ContentValues();
                    values.put("nama", nama);

                    if (editItem == null) {
                        db.insert("alternatif", null, values);
                    } else {
                        db.update("alternatif", values, "id = ?", new
                                String[]{String.valueOf(editItem.id)});
                    }

                    loadData();
                })
                .setNegativeButton("Batal", null)
                .show();
    }

    private void deleteAlternatif(Alternatif alternatif) {
        new AlertDialog.Builder(this)
                .setTitle("Hapus Alternatif")
                .setMessage("Yakin ingin menghapus " + alternatif.nama + "?")
                .setPositiveButton("Hapus", (dialog, which) -> {
                    db.delete("alternatif", "id = ?", new
                            String[]{String.valueOf(alternatif.id)});
                    db.delete("nilai_alternatif", "id_alternatif = ?", new
                            String[]{String.valueOf(alternatif.id)});
                    loadData();
                })
                .setNegativeButton("Batal", null)
                .show();
    }

}
