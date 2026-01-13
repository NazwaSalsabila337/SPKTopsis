package com.example.pertemuan9_topsis;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button btnKriteria, btnAlternatif, btnInputNilai, btnHitungTOPSIS;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnKriteria = findViewById(R.id.btnKriteria);
        btnAlternatif = findViewById(R.id.btnAlternatif);
        btnInputNilai = findViewById(R.id.btnInputNilai);
        btnHitungTOPSIS = findViewById(R.id.btnHitungTOPSIS);

        btnKriteria.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, KriteriaActivity.class);
            startActivity(intent);
        });

        btnAlternatif.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AlternatifActivity.class);
            startActivity(intent);
        });

        btnInputNilai.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, InputNilaiActivity.class);
            startActivity(intent);
        });
        btnHitungTOPSIS.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, HasilActivity.class);
            startActivity(intent);
        });
    }
}