package com.hiddenspots.service;

import com.hiddenspots.model.Conseil;
import com.hiddenspots.model.Role;
import com.hiddenspots.model.User;
import com.hiddenspots.repository.ConseilRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ConseilService {

    private final ConseilRepository conseilRepository;
    private final UserService userService;

    public ConseilService(ConseilRepository conseilRepository, UserService userService) {
        this.conseilRepository = conseilRepository;
        this.userService = userService;
    }

    public Conseil publierConseil(Conseil conseil, Long auteurId) {
        User auteur = userService.getById(auteurId);

        if (auteur.getRole() != Role.LOCAL) {
            throw new IllegalStateException("Seuls les locaux peuvent publier un conseil");
        }

        if (!conseil.getRegionCible().equalsIgnoreCase(auteur.getRegion())) {
            throw new IllegalStateException("Un local ne peut poster que dans sa propre région");
        }

        conseil.setAuteur(auteur);
        Conseil saved = conseilRepository.save(conseil);
        userService.mettreAJourCertification(auteurId);
        return saved;
    }

    public void likerConseil(Long conseilId) {
        Conseil conseil = conseilRepository.findById(conseilId)
                .orElseThrow(() -> new RuntimeException("Conseil non trouvé"));
        conseil.setLikes(conseil.getLikes() + 1);
        conseilRepository.save(conseil);
    }

    public List<Conseil> findByRegion(String region) {
        return conseilRepository.findByRegionCibleOrderByLikesDesc(region);
    }

    public List<Conseil> findAll() {
        return conseilRepository.findAll();
    }

    public List<String> findAllRegions() {
        return conseilRepository.findAll()
                .stream()
                .map(Conseil::getRegionCible)
                .distinct()
                .collect(Collectors.toList());
    }
}