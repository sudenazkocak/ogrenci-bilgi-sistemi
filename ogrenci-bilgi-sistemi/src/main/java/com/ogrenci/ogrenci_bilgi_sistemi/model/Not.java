package com.ogrenci.ogrenci_bilgi_sistemi.model;

public class Not {

    private int vize;
    private int fin;

    public Not(int vize, int fin) {
        this.vize = vize;
        this.fin = fin;
    }

    public int getVize() {
        return vize;
    }

    public int getFin() {
        return fin;
    }

    public double getOrtalama() {
        return vize * 0.4 + fin * 0.6;
    }

public String getHarfNotu() {
    double o = getOrtalama();

    if (o >= 90) return "AA";
    if (o >= 85) return "BA";
    if (o >= 80) return "BB";
    if (o >= 75) return "CB";
    if (o >= 70) return "CC";
    if (o >= 60) return "DC";
    if (o >= 50) return "DD";
    return "FF";
}


}


