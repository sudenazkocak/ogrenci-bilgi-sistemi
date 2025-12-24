package com.ogrenci.ogrenci_bilgi_sistemi.service;
import com.ogrenci.ogrenci_bilgi_sistemi.model.Ders;
import com.ogrenci.ogrenci_bilgi_sistemi.model.Not;
import com.ogrenci.ogrenci_bilgi_sistemi.model.Ogrenci;
import com.ogrenci.ogrenci_bilgi_sistemi.model.*;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class DersService {

    private final OgrenciService ogrenciService;

    public DersService(OgrenciService ogrenciService) {
        this.ogrenciService = ogrenciService;
    }

    // =========================
    // DERS EKLE
    // =========================
    public void dersEkle(int ogrenciId, String dersKodu) {

        Ogrenci ogrenci = ogrenciService.ogrenciBul(ogrenciId);
        if (ogrenci == null) return;

        for (Ders d : DersKatalogu.tumDersler()) {

            if (d.getKod().equals(dersKodu)) {

                // 🔥 DOĞRU CONSTRUCTOR (BOLUM EKLİ)
                Ders yeni = new Ders(
                        d.getAd(),
                        d.getKod(),
                        d.getKredi(),
                        d.getBolum()
                );

                yeni.setOgretmen(d.getOgretmen());

                ogrenci.dersEkle(yeni);
                return;
            }
        }
    }

    // =========================
    // NOT EKLE (VİZE + FİNAL)
    // =========================
 public void notGir(Integer ogrenciId, String dersKod, int vize, int fin) {

    if (ogrenciId == null || dersKod == null) return;

    Ogrenci ogrenci = ogrenciService.ogrenciBul(ogrenciId);
    if (ogrenci == null) return;

    for (Ders d : ogrenci.getDersler()) {
        if (d.getKod().equals(dersKod)) {
            d.setNot(new Not(vize, fin));
            return;
        }
    }
}

    // =========================
// ÖĞRETMENE GÖRE DERSLER
// =========================
public List<Ders> ogretmeneGoreDersler(int ogretmenId) {

    List<Ders> sonuc = new ArrayList<>();

    for (Ders d : DersKatalogu.tumDersler()) {
        if (d.getOgretmen() != null &&
            d.getOgretmen().getId() == ogretmenId) {

            sonuc.add(d);
        }
    }
    return sonuc;
}

}



