package com.hiddenspots.controller;

import com.hiddenspots.model.Region;
import com.hiddenspots.service.RegionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/regions")
public class RegionController {

    private final RegionService regionService;

    public RegionController(RegionService regionService) {
        this.regionService = regionService;
    }

    // Liste toutes les régions
    @GetMapping
    public String liste(Model model) {
        model.addAttribute("regions", regionService.findAll());
        model.addAttribute("newRegion", new Region());
        return "admin/regions";
    }

    // Ajouter une région
    @PostMapping("/ajouter")
    public String ajouter(
            @RequestParam String nom,
            @RequestParam String pays,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) String photo) {
        Region region = new Region();
        region.setNom(nom);
        region.setPays(pays);
        region.setDescription(description);
        region.setPhoto(photo);
        regionService.creer(region);
        return "redirect:/admin/regions";
    }

    // Supprimer une région
    @PostMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Long id) {
        regionService.supprimer(id);
        return "redirect:/admin/regions";
    }

    // Modifier une région
    @PostMapping("/modifier/{id}")
    public String modifier(
            @PathVariable Long id,
            @RequestParam String nom,
            @RequestParam String pays,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) String photo) {
        Region regionData = new Region();
        regionData.setNom(nom);
        regionData.setPays(pays);
        regionData.setDescription(description);
        regionData.setPhoto(photo);
        regionService.modifier(id, regionData);
        return "redirect:/admin/regions";
    }
}