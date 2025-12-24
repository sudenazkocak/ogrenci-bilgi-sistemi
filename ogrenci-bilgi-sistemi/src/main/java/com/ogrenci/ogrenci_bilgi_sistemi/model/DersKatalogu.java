package com.ogrenci.ogrenci_bilgi_sistemi.model;

import java.util.ArrayList;
import java.util.List;

public class DersKatalogu {

    public static List<Ders> tumDersler() {

        // =========================
        // BÖLÜMLER
        // =========================
        Bolum yazilim = new Bolum(
                1,
                "Yazılım Mühendisliği",
                "Mühendislik Fakültesi"
        );

        Bolum bilgisayar = new Bolum(
                2,
                "Bilgisayar Mühendisliği",
                "Mühendislik Fakültesi"
        );

        // =========================
        // ÖĞRETMENLER
        // =========================
        Ogretmen o1 = new Ogretmen(
                1,
                "Ahmet",
                "Yılmaz",
                "Yazılım"
        );

        Ogretmen o2 = new Ogretmen(
                2,
                "Ayşe",
                "Demir",
                "Bilgisayar"
        );

        Ogretmen o3 = new Ogretmen(
                3,
                "Mehmet",
                "Kaya",
                "Web"
        );

        // =========================
        // DERSLER
        // =========================
        List<Ders> dersler = new ArrayList<>();

        Ders d1 = new Ders(
                "Nesne Tabanlı Programlama",
                "YAZ101",
                4,
                yazilim
        );
        d1.setOgretmen(o1);

        Ders d2 = new Ders(
                "Veri Yapıları",
                "BIL202",
                4,
                bilgisayar
        );
        d2.setOgretmen(o2);

        Ders d3 = new Ders(
                "Web Programlama",
                "WEB303",
                3,
                yazilim
        );
        d3.setOgretmen(o3);

        // =========================
        // KATALOĞA EKLE
        // =========================
        dersler.add(d1);
        dersler.add(d2);
        dersler.add(d3);

        return dersler;
    }
}




