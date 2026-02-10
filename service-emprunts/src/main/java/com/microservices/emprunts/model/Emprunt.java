package com.microservices.emprunts.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "emprunts")
public class Emprunt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Long livreId;
    private Long userId;
    private LocalDate dateEmprunt;
    private LocalDate dateRetour;
    
    // Constructeurs
    public Emprunt() {}
    
    public Emprunt(Long livreId, Long userId, LocalDate dateEmprunt, LocalDate dateRetour) {
        this.livreId = livreId;
        this.userId = userId;
        this.dateEmprunt = dateEmprunt;
        this.dateRetour = dateRetour;
    }
    
    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getLivreId() { return livreId; }
    public void setLivreId(Long livreId) { this.livreId = livreId; }
    
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    
    public LocalDate getDateEmprunt() { return dateEmprunt; }
    public void setDateEmprunt(LocalDate dateEmprunt) { this.dateEmprunt = dateEmprunt; }
    
    public LocalDate getDateRetour() { return dateRetour; }
    public void setDateRetour(LocalDate dateRetour) { this.dateRetour = dateRetour; }
}
