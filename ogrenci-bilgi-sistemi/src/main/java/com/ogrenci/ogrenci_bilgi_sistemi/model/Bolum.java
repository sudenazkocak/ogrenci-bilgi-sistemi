package com.ogrenci.ogrenci_bilgi_sistemi.model;

public class Bolum {

    private int id;
    private String ad;
    private String fakulte;

    public Bolum(int id, String ad, String fakulte) {
        this.id = id;
        this.ad = ad;
        this.fakulte = fakulte;
    }

    public int getId() {
        return id;
    }

    public String getAd() {
        return ad;
    }

    public String getFakulte() {
        return fakulte;
    }

    @Override
    public String toString() {
        return ad;
    }
}

