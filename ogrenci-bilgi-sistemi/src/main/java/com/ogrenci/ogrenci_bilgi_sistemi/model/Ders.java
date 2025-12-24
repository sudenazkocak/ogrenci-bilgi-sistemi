package com.ogrenci.ogrenci_bilgi_sistemi.model;

public class Ders {

    private String ad;
    private String kod;
    private int kredi;

    private Bolum bolum;        // 🔥 EKLENDİ
    private Ogretmen ogretmen;
    private Not not;

    public Ders(String ad, String kod, int kredi, Bolum bolum) {
        this.ad = ad;
        this.kod = kod;
        this.kredi = kredi;
        this.bolum = bolum;
    }

    public String getAd() {
        return ad;
    }

    public String getKod() {
        return kod;
    }

    public int getKredi() {
        return kredi;
    }

    public Bolum getBolum() {
        return bolum;
    }

    public Ogretmen getOgretmen() {
        return ogretmen;
    }

    public void setOgretmen(Ogretmen ogretmen) {
        this.ogretmen = ogretmen;
    }

    public Not getNot() {
        return not;
    }

    public void setNot(Not not) {
        this.not = not;
    }
}








