package com.ogrenci.ogrenci_bilgi_sistemi.model;

public class Ogretmen {

    private int id;
    private String ad;
    private String soyad;
    private String brans;

    public Ogretmen(int id, String ad, String soyad, String brans) {
        this.id = id;
        this.ad = ad;
        this.soyad = soyad;
        this.brans = brans;
    }

    public int getId() { return id; }
    public String getAd() { return ad; }
    public String getSoyad() { return soyad; }
    public String getBrans() { return brans; }

    public String getAdSoyad() {
        return ad + " " + soyad;
    }
}


