package com.ogrenci.ogrenci_bilgi_sistemi.service;

import com.ogrenci.ogrenci_bilgi_sistemi.model.Ogrenci;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DosyaService {

    public List<Ogrenci> oku() {
        return new ArrayList<>();
    }

    public void kaydet(List<Ogrenci> ogrenciler) {
        // Şimdilik boş
    }
}



