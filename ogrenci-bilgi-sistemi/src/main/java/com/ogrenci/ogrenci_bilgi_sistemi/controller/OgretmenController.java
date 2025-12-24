package com.ogrenci.ogrenci_bilgi_sistemi.controller;

import com.ogrenci.ogrenci_bilgi_sistemi.model.Ogretmen;
import com.ogrenci.ogrenci_bilgi_sistemi.service.DersService;
import com.ogrenci.ogrenci_bilgi_sistemi.service.OgretmenService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class OgretmenController {

    private final OgretmenService ogretmenService;
    private final DersService dersService;

    public OgretmenController(
            OgretmenService ogretmenService,
            DersService dersService
    ) {
        this.ogretmenService = ogretmenService;
        this.dersService = dersService;
    }

    // =========================
    // ÖĞRETMEN LİSTESİ
    // =========================
    @GetMapping("/ogretmenler")
    public String ogretmenler(Model model) {

        model.addAttribute(
                "ogretmenler",
                ogretmenService.tumOgretmenler()
        );

        return "ogretmenler";
    }

    // =========================
    // ÖĞRETMEN DETAY
    // =========================
    @GetMapping("/ogretmen/{id}")
    public String ogretmenDetay(
            @PathVariable int id,
            Model model
    ) {

        Ogretmen ogretmen = ogretmenService.ogretmenBul(id);
        if (ogretmen == null) {
            return "redirect:/ogretmenler";
        }

        model.addAttribute("ogretmen", ogretmen);
        model.addAttribute(
                "dersler",
                dersService.ogretmeneGoreDersler(id)
        );

        return "ogretmen-detay";
    }
}





