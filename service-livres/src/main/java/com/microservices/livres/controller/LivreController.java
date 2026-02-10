package com.microservices.livres.controller;

import com.microservices.livres.model.Livre;
import com.microservices.livres.redis.RedisPublisher;
import com.microservices.livres.service.LivreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/livres")
public class LivreController {
    
    @Autowired
    private LivreService service;
    
    @Autowired
    private RedisPublisher redisPublisher;
    
    // GET tous les livres
    @GetMapping
    public List<Livre> getAllLivres() {
        return service.getAllLivres();
    }
    
    // GET livre par ID
    @GetMapping("/{id}")
    public ResponseEntity<Livre> getLivreById(@PathVariable Long id) {
        Optional<Livre> livre = service.getLivreById(id);
        return livre.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }
    
    // POST créer un livre
    @PostMapping
    public Livre createLivre(@RequestBody Livre livre) {
        Livre saved = service.saveLivre(livre);
        // Publie vers Redis
        redisPublisher.publish("Livre créé: " + saved.getTitre());
        return saved;
    }
    
    // PUT mettre à jour un livre
    @PutMapping("/{id}")
    public ResponseEntity<Livre> updateLivre(@PathVariable Long id, @RequestBody Livre livre) {
        Livre updated = service.updateLivre(id, livre);
        if (updated != null) {
            redisPublisher.publish("Livre modifié: " + updated.getTitre());
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }
    
    // DELETE supprimer un livre
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLivre(@PathVariable Long id) {
        if (service.deleteLivre(id)) {
            redisPublisher.publish("Livre supprimé ID: " + id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
