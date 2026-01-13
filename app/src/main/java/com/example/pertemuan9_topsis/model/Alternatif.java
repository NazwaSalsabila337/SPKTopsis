package com.example.pertemuan9_topsis.model;

import java.util.HashMap;

public class Alternatif {

    public int id;
    public String nama;
    public HashMap<Integer, Double> nilaiKriteria = new HashMap<>();

    public Alternatif(int id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    public void setNilai(int idKriteria, double nilai) {
        nilaiKriteria.put(idKriteria, nilai);
    }

    public double getNilai(int idKriteria) {
        return nilaiKriteria.containsKey(idKriteria) ? nilaiKriteria.get(idKriteria) :
                0.0;
    }

}
