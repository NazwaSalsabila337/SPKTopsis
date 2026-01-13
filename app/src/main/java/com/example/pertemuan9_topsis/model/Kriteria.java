package com.example.pertemuan9_topsis.model;

public class Kriteria {

    public int id;
    public String nama;
    public double bobot;
    public String tipe; // "benefit" atau "cost"

    public Kriteria(int id, String nama, double bobot, String tipe) {
        this.id = id;
        this.nama = nama;
        this.bobot = bobot;
        this.tipe = tipe;
    }

    @Override
    public String toString() {
        return nama + " (" + tipe + ")";
    }
}
