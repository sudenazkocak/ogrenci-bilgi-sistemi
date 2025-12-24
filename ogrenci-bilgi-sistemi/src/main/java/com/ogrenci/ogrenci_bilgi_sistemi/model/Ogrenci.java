package com.ogrenci.ogrenci_bilgi_sistemi.model;

import java.util.ArrayList;
import java.util.List;

public class Ogrenci {

    private int id;
    private String ad;
    private String soyad;
    private Bolum bolum;
    private List<Ders> dersler = new ArrayList<>();

    public Ogrenci(int id, String ad, String soyad, Bolum bolum) {
        this.id = id;
        this.ad = ad;
        this.soyad = soyad;
        this.bolum = bolum;
    }

    // =========================
    // GETTERLAR
    // =========================
    public int getId() {
        return id;
    }

    public String getAd() {
        return ad;
    }

    public String getSoyad() {
        return soyad;
    }

    public Bolum getBolum() {
        return bolum;
    }

    public List<Ders> getDersler() {
        return dersler;
    }

    // =========================
    // DERS EKLE
    // =========================
    public void dersEkle(Ders ders) {
        this.dersler.add(ders);
    }
}



