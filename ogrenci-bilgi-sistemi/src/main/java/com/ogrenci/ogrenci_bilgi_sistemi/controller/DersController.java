package com.ogrenci.ogrenci_bilgi_sistemi.controller;
import com.ogrenci.ogrenci_bilgi_sistemi.model.DersKatalogu;
import com.ogrenci.ogrenci_bilgi_sistemi.service.DersService;
import com.ogrenci.ogrenci_bilgi_sistemi.service.OgrenciService;

import java.util.Map;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DersController {

    private final DersService dersService;
    private final OgrenciService ogrenciService;

    public DersController(DersService dersService,
                          OgrenciService ogrenciService) {
        this.dersService = dersService;
        this.ogrenciService = ogrenciService;
    }

    // =========================
    // DERSLER SAYFASI
    // =========================
    @GetMapping("/dersler")
    public String dersler(Model model) {

        model.addAttribute("ogrenciler",
                ogrenciService.ogrencileriGetir());

        model.addAttribute("katalog",
                DersKatalogu.tumDersler());

        return "dersler";
    }

    // =========================
    // DERS EKLE
    // =========================
    @PostMapping("/ders-ekle")
    public String dersEkle(
            @RequestParam("ogrenciId") Integer ogrenciId,
            @RequestParam("dersKodu") String dersKodu
    ) {
         if (ogrenciId == null || dersKodu == null) {
        return "redirect:/dersler";
    }

        dersService.dersEkle(ogrenciId, dersKodu);
        return "redirect:/dersler";
    }

@PostMapping("/not-gir")
public String notGir(@RequestParam Map<String, String> params) {

    try {
        Integer ogrenciId = Integer.parseInt(params.get("ogrenciId"));
        String dersKod = params.get("dersKod");
        int vize = Integer.parseInt(params.get("vize"));
        int fin = Integer.parseInt(params.get("fin"));

        dersService.notGir(ogrenciId, dersKod, vize, fin);

    } catch (Exception e) {
        return "redirect:/dersler";
    }

    return "redirect:/dersler";
}

}





