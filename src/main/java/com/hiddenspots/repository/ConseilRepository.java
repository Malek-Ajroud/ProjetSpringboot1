package com.hiddenspots.repository;

import com.hiddenspots.model.Conseil;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ConseilRepository extends JpaRepository<Conseil, Long> {
    List<Conseil> findByRegionCibleOrderByLikesDesc(String region);
    long countByAuteurId(Long auteurId);
}
