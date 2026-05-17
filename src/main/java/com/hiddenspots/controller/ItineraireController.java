package com.hiddenspots.controller;

import com.hiddenspots.model.Difficulte;
import com.hiddenspots.model.Itineraire;
import com.hiddenspots.service.ItineraireService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/itineraires")
public class ItineraireController {
    private final ItineraireService itineraireService;

    public ItineraireController(ItineraireService itineraireService) {
        this.itineraireService = itineraireService;
    }

    @PostMapping("/")
    public ResponseEntity<?> creer(@RequestBody Itineraire itineraire, @RequestParam Long createurId) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(itineraireService.creerItineraire(itineraire, createurId));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/quiz")
    public ResponseEntity<?> quiz(
            @RequestParam String region,
            @RequestParam double budgetMax,
            @RequestParam int dureeMax,
            @RequestParam Difficulte difficulte) {
        return ResponseEntity.ok(itineraireService.filtrerParQuiz(region, budgetMax, dureeMax, difficulte));
    }
}
