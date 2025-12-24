package com.ogrenci.ogrenci_bilgi_sistemi.service;

import com.ogrenci.ogrenci_bilgi_sistemi.model.*;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OgrenciService {

    private final List<Ogrenci> ogrenciler = new ArrayList<>();

    public OgrenciService() {

        // =========================
        // ÖRNEK BÖLÜMLER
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
        // ÖRNEK ÖĞRENCİLER
        // =========================
        ogrenciler.add(
                new Ogrenci(1, "Rukiye", "Karagöz", yazilim)
        );

        ogrenciler.add(
                new Ogrenci(2, "Sude", "Koçak", bilgisayar)
        );
        ogrenciler.add(
            new Ogrenci(3,"Esra","Karaca",yazilim)
        );
    }

    // =========================
    // TÜM ÖĞRENCİLER
    // =========================
    public List<Ogrenci> ogrencileriGetir() {
        return ogrenciler;
    }

    // =========================
    // ID İLE ÖĞRENCİ BUL
    // =========================
    public Ogrenci ogrenciBul(int id) {

        for (Ogrenci o : ogrenciler) {
            if (o.getId() == id) {
                return o;
            }
        }
        return null;
    }

    // =========================
    // ÖĞRENCİ EKLE
    // =========================
    public void ogrenciEkle(
            String ad,
            String soyad,
            String bolumAdi
    ) {

        Bolum bolum = new Bolum(
                ogrenciler.size() + 1,
                bolumAdi,
                "Mühendislik Fakültesi"
        );

        int yeniId = ogrenciler.size() + 1;

        ogrenciler.add(
                new Ogrenci(yeniId, ad, soyad, bolum)
        );
    }

    // =========================
    // TOPLAM KREDİ
    // =========================
    public int toplamKredi(Ogrenci ogrenci) {

        int toplam = 0;
        for (Ders d : ogrenci.getDersler()) {
            toplam += d.getKredi();
        }
        return toplam;
    }

    // =========================
    // GENEL ORTALAMA
    // =========================
    public double genelOrtalama(Ogrenci ogrenci) {

        double toplam = 0;
        int sayac = 0;

        for (Ders d : ogrenci.getDersler()) {
            if (d.getNot() != null) {
                toplam += d.getNot().getOrtalama();
                sayac++;
            }
        }
        return sayac == 0 ? 0 : toplam / sayac;
    }
}
