package com.hiddenspots.service;

import com.hiddenspots.model.Difficulte;
import com.hiddenspots.model.Itineraire;
import com.hiddenspots.model.Role;
import com.hiddenspots.model.User;
import com.hiddenspots.repository.ItineraireRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class ItineraireService {
    private final ItineraireRepository itineraireRepository;
    private final UserService userService;

    public ItineraireService(ItineraireRepository itineraireRepository, UserService userService) {
        this.itineraireRepository = itineraireRepository;
        this.userService = userService;
    }

    // RÈGLE MÉTIER : filtrerParQuiz(String region, double budgetMax, int dureeMax, Difficulte difficulte)
    public List<Itineraire> filtrerParQuiz(String region, double budgetMax, int dureeMax, Difficulte difficulte) {
        List<Itineraire> results = itineraireRepository.filtrerParQuiz(region, budgetMax, dureeMax, difficulte);
        
        // Si aucun résultat, retourner tous les itinéraires de la région sans filtre (suggestion de repli)
        if (results.isEmpty()) {
            return itineraireRepository.findByRegion(region);
        }
        return results;
    }

    // RÈGLE MÉTIER : creerItineraire(Itineraire it, Long createurId) : vérifier que le créateur est LOCAL avant de sauvegarder
    public Itineraire creerItineraire(Itineraire it, Long createurId) {
        User createur = userService.getById(createurId);
        if (createur.getRole() != Role.LOCAL) {
            throw new IllegalStateException("Seuls les locaux peuvent créer un itinéraire");
        }
        it.setCreateur(createur);
        return itineraireRepository.save(it);
    }
}
