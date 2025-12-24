package com.ogrenci.ogrenci_bilgi_sistemi.controller;

import com.ogrenci.ogrenci_bilgi_sistemi.service.RaporService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RaporController {

    private final RaporService raporService;

    public RaporController(RaporService raporService) {
        this.raporService = raporService;
    }

    @GetMapping("/rapor")
    public String rapor(Model model) {

        model.addAttribute("toplamOgrenci", raporService.toplamOgrenci());
        model.addAttribute("toplamDers", raporService.toplamDers());
        model.addAttribute("gecen", raporService.gecenOgrenciSayisi());
        model.addAttribute("kalan", raporService.kalanOgrenciSayisi());
        model.addAttribute("oran", raporService.gecmeOrani());

        // 🔥 detaylı tablo
        model.addAttribute("detayliRapor", raporService.detayliRapor());

        return "rapor";
    }
}




