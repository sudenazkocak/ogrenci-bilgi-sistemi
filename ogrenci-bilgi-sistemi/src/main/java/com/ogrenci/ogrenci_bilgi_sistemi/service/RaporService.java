package com.ogrenci.ogrenci_bilgi_sistemi.service;

import com.ogrenci.ogrenci_bilgi_sistemi.model.Ders;
import com.ogrenci.ogrenci_bilgi_sistemi.model.Ogrenci;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RaporService {

    private final OgrenciService ogrenciService;

    public RaporService(OgrenciService ogrenciService) {
        this.ogrenciService = ogrenciService;
    }

    // ===============================
    // 📊 ÖZET RAPORLAR
    // ===============================

    public int toplamOgrenci() {
        return ogrenciService.ogrencileriGetir().size();
    }

    public int toplamDers() {
        int sayi = 0;
        for (Ogrenci o : ogrenciService.ogrencileriGetir()) {
            sayi += o.getDersler().size();
        }
        return sayi;
    }

    public int gecenOgrenciSayisi() {
        int sayi = 0;

        for (Ogrenci o : ogrenciService.ogrencileriGetir()) {
            boolean gecti = false;

            for (Ders d : o.getDersler()) {
                if (d.getNot() != null && d.getNot().getOrtalama() >= 60) {
                    gecti = true;
                    break;
                }
            }

            if (gecti) {
                sayi++;
            }
        }
        return sayi;
    }

    public int kalanOgrenciSayisi() {
        return toplamOgrenci() - gecenOgrenciSayisi();
    }

    public double gecmeOrani() {
        if (toplamOgrenci() == 0) return 0;
        return (gecenOgrenciSayisi() * 100.0) / toplamOgrenci();
    }

    // ===============================
    // 📋 DETAYLI RAPOR
    // Öğrenci – Ders – Öğretmen – Durum
    // ===============================

    public List<String[]> detayliRapor() {

        List<String[]> rapor = new ArrayList<>();

        for (Ogrenci o : ogrenciService.ogrencileriGetir()) {
            for (Ders d : o.getDersler()) {

                if (d.getNot() != null) {

                    String ogrenciAd = o.getAd() + " " + o.getSoyad();
                    String dersAd = d.getAd();

                    String ogretmenAd =
                            (d.getOgretmen() != null)
                                    ? d.getOgretmen().getAdSoyad()
                                    : "Bilinmiyor";

                    String ortalama = String.valueOf(d.getNot().getOrtalama());
                    String durum = d.getNot().getOrtalama() >= 60
                            ? "GEÇTİ"
                            : "KALDI";

                    rapor.add(new String[]{
                            ogrenciAd,
                            dersAd,
                            ogretmenAd,
                            ortalama,
                            durum
                    });
                }
            }
        }
        return rapor;
    }
}


