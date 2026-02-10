package com.microservices.utilisateurs.controller;

import com.microservices.utilisateurs.model.Utilisateur;
import com.microservices.utilisateurs.redis.RedisPublisher;
import com.microservices.utilisateurs.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/utilisateurs")
public class UtilisateurController {
    
    @Autowired
    private UtilisateurService service;
    
    @Autowired
    private RedisPublisher redisPublisher;
    
    // GET tous les utilisateurs
    @GetMapping
    public List<Utilisateur> getAllUtilisateurs() {
        return service.getAllUtilisateurs();
    }
    
    // GET utilisateur par ID
    @GetMapping("/{id}")
    public ResponseEntity<Utilisateur> getUtilisateurById(@PathVariable Long id) {
        Optional<Utilisateur> utilisateur = service.getUtilisateurById(id);
        return utilisateur.map(ResponseEntity::ok)
                          .orElse(ResponseEntity.notFound().build());
    }
    
    // POST créer un utilisateur
    @PostMapping
    public Utilisateur createUtilisateur(@RequestBody Utilisateur utilisateur) {
        Utilisateur saved = service.saveUtilisateur(utilisateur);
        // Publie vers Redis
        redisPublisher.publish("Utilisateur créé: " + saved.getNom());
        return saved;
    }
    
    // PUT mettre à jour un utilisateur
    @PutMapping("/{id}")
    public ResponseEntity<Utilisateur> updateUtilisateur(@PathVariable Long id, @RequestBody Utilisateur utilisateur) {
        Utilisateur updated = service.updateUtilisateur(id, utilisateur);
        if (updated != null) {
            redisPublisher.publish("Utilisateur modifié: " + updated.getNom());
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }
    
    // DELETE supprimer un utilisateur
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUtilisateur(@PathVariable Long id) {
        if (service.deleteUtilisateur(id)) {
            redisPublisher.publish("Utilisateur supprimé ID: " + id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
