package com.hiddenspots.service;

import com.hiddenspots.model.Region;
import com.hiddenspots.repository.RegionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class RegionService {

    private final RegionRepository regionRepository;

    public RegionService(RegionRepository regionRepository) {
        this.regionRepository = regionRepository;
    }

    public List<Region> findAll() {
        return regionRepository.findAll();
    }

    public Region findById(Long id) {
        return regionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Région non trouvée"));
    }

    // RÈGLE MÉTIER : seul l'admin peut créer
    public Region creer(Region region) {
        if (region.getNom() == null || region.getNom().isEmpty()) {
            throw new IllegalStateException("Le nom de la région est obligatoire");
        }
        return regionRepository.save(region);
    }

    // RÈGLE MÉTIER : seul l'admin peut modifier
    public Region modifier(Long id, Region regionData) {
        Region region = findById(id);
        region.setNom(regionData.getNom());
        region.setPays(regionData.getPays());
        region.setDescription(regionData.getDescription());
        region.setPhoto(regionData.getPhoto());
        return regionRepository.save(region);
    }

    // RÈGLE MÉTIER : seul l'admin peut supprimer
    public void supprimer(Long id) {
        regionRepository.deleteById(id);
    }
}