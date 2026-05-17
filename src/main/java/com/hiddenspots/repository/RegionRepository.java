package com.hiddenspots.repository;

import com.hiddenspots.model.Region;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RegionRepository extends JpaRepository<Region, Long> {
    List<Region> findByNomContainingIgnoreCase(String nom);
}