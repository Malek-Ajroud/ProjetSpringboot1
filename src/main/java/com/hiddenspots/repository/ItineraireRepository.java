package com.hiddenspots.repository;

import com.hiddenspots.model.Difficulte;
import com.hiddenspots.model.Itineraire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ItineraireRepository extends JpaRepository<Itineraire, Long> {
    @Query("SELECT i FROM Itineraire i WHERE i.region = :region AND i.budget <= :budgetMax AND i.duree <= :dureeMax AND i.difficulte = :difficulte")
    List<Itineraire> filtrerParQuiz(
        @Param("region") String region, 
        @Param("budgetMax") double budgetMax, 
        @Param("dureeMax") int dureeMax, 
        @Param("difficulte") Difficulte difficulte
    );

    List<Itineraire> findByRegion(String region);
}
