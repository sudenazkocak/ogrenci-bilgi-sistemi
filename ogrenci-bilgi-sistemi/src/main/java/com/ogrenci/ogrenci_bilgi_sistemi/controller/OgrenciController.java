package com.ogrenci.ogrenci_bilgi_sistemi.controller;

import com.ogrenci.ogrenci_bilgi_sistemi.model.Ogrenci;
import com.ogrenci.ogrenci_bilgi_sistemi.service.OgrenciService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class OgrenciController {

    private final OgrenciService ogrenciService;

    public OgrenciController(OgrenciService ogrenciService) {
        this.ogrenciService = ogrenciService;
    }

    // =========================
    // ANA SAYFA
    // =========================
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("ogrenciler", ogrenciService.ogrencileriGetir());
        return "index";
    }

    // =========================
    // ÖĞRENCİ EKLE
    // =========================
    @PostMapping("/ekle")
    public String ogrenciEkle(
            @RequestParam String ad,
            @RequestParam String soyad,
            @RequestParam String bolum
    ) {
        ogrenciService.ogrenciEkle(ad, soyad, bolum);
        return "redirect:/";
    }

    // =========================
    // SADECE GÖRÜNTÜLEME
    // =========================
    @GetMapping("/ogrenci-goruntule")
    public String ogrenciGoruntule(Model model) {
        model.addAttribute("ogrenciler", ogrenciService.ogrencileriGetir());
        return "ogrenci-goruntule";
    }

    // =========================
    // ÖĞRENCİ DETAY
    // =========================
    @GetMapping("/ogrenci/{id}")
    public String ogrenciDetay(@PathVariable int id, Model model) {

        Ogrenci ogrenci = ogrenciService.ogrenciBul(id);
        if (ogrenci == null) {
            return "redirect:/";
        }

        model.addAttribute("ogrenci", ogrenci);
        model.addAttribute("toplamKredi",
                ogrenciService.toplamKredi(ogrenci));
        model.addAttribute("ortalama",
                ogrenciService.genelOrtalama(ogrenci));

        return "ogrenci-detay";
    }
}





