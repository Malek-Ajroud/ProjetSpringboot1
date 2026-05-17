package com.hiddenspots.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "messages")
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String contenu;

    private boolean lu = false;

    private LocalDateTime dateEnvoi = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "envoyeur_id", nullable = false)
    private User envoyeur;

    @ManyToOne
    @JoinColumn(name = "destinataire_id", nullable = false)
    private User destinataire;

    public Message() {}

    public Message(Long id, String contenu, boolean lu, LocalDateTime dateEnvoi, User envoyeur, User destinataire) {
        this.id = id;
        this.contenu = contenu;
        this.lu = lu;
        this.dateEnvoi = dateEnvoi;
        this.envoyeur = envoyeur;
        this.destinataire = destinataire;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getContenu() { return contenu; }
    public void setContenu(String contenu) { this.contenu = contenu; }
    public boolean isLu() { return lu; }
    public void setLu(boolean lu) { this.lu = lu; }
    public LocalDateTime getDateEnvoi() { return dateEnvoi; }
    public void setDateEnvoi(LocalDateTime dateEnvoi) { this.dateEnvoi = dateEnvoi; }
    public User getEnvoyeur() { return envoyeur; }
    public void setEnvoyeur(User envoyeur) { this.envoyeur = envoyeur; }
    public User getDestinataire() { return destinataire; }
    public void setDestinataire(User destinataire) { this.destinataire = destinataire; }
}
