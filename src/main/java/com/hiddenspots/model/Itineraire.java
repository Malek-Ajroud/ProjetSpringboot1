package com.hiddenspots.model;

import jakarta.persistence.*;

@Entity
@Table(name = "itineraires")
public class Itineraire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private int duree; // en jours

    @Column(nullable = false)
    private double budget; // en TND

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Difficulte difficulte;

    @Column(nullable = false)
    private String region;

    @ManyToOne
    @JoinColumn(name = "createur_id", nullable = false)
    private User createur;

    public Itineraire() {}

    public Itineraire(Long id, String titre, String description, int duree, double budget, Difficulte difficulte, String region, User createur) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.duree = duree;
        this.budget = budget;
        this.difficulte = difficulte;
        this.region = region;
        this.createur = createur;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getDuree() { return duree; }
    public void setDuree(int duree) { this.duree = duree; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public Difficulte getDifficulte() { return difficulte; }
    public void setDifficulte(Difficulte difficulte) { this.difficulte = difficulte; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public User getCreateur() { return createur; }
    public void setCreateur(User createur) { this.createur = createur; }
}
