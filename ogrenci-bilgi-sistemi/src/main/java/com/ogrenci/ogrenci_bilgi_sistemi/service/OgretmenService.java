package com.ogrenci.ogrenci_bilgi_sistemi.service;

import com.ogrenci.ogrenci_bilgi_sistemi.model.Ogretmen;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OgretmenService {

    private final List<Ogretmen> ogretmenler = new ArrayList<>();

    // 🔥 UYGULAMA AÇILIRKEN OTOMATİK DOLAR
    public OgretmenService() {
        ogretmenler.add(new Ogretmen(1, "Ahmet", "Yılmaz", "Bilgisayar"));
        ogretmenler.add(new Ogretmen(2, "Ayşe", "Demir", "Matematik"));
        ogretmenler.add(new Ogretmen(3, "Mehmet", "Kaya", "Yazılım"));
    }

    public List<Ogretmen> tumOgretmenler() {
        return ogretmenler;
    }
    public Ogretmen ogretmenBul(int id) {
        for (Ogretmen o : ogretmenler) {
            if (o.getId() == id) {
                return o;
            }
        }
        return null;
    }

  

}




