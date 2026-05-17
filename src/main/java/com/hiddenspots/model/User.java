package com.hiddenspots.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String motDePasse; // encodé BCrypt

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    private String region; // ville du local (ex: "Tunis")

    private int nbConseils = 0;

    private boolean certifie = false;

    public User() {}

    public User(Long id, String nom, String email, String motDePasse, Role role, String region, int nbConseils, boolean certifie) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.motDePasse = motDePasse;
        this.role = role;
        this.region = region;
        this.nbConseils = nbConseils;
        this.certifie = certifie;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public int getNbConseils() { return nbConseils; }
    public void setNbConseils(int nbConseils) { this.nbConseils = nbConseils; }
    public boolean isCertifie() { return certifie; }
    public void setCertifie(boolean certifie) { this.certifie = certifie; }
}
