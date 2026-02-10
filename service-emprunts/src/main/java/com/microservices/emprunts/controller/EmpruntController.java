package com.microservices.emprunts.controller;

import com.microservices.emprunts.model.Emprunt;
import com.microservices.emprunts.redis.RedisPublisher;
import com.microservices.emprunts.service.EmpruntService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/emprunts")
public class EmpruntController {
    
    @Autowired
    private EmpruntService service;
    
    @Autowired
    private RedisPublisher redisPublisher;
    
    // GET tous les emprunts
    @GetMapping
    public List<Emprunt> getAllEmprunts() {
        return service.getAllEmprunts();
    }
    
    // GET emprunt par ID
    @GetMapping("/{id}")
    public ResponseEntity<Emprunt> getEmpruntById(@PathVariable Long id) {
        Optional<Emprunt> emprunt = service.getEmpruntById(id);
        return emprunt.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }
    
    // POST créer un emprunt
    @PostMapping
    public Emprunt createEmprunt(@RequestBody Emprunt emprunt) {
        Emprunt saved = service.saveEmprunt(emprunt);
        // Publie vers Redis
        redisPublisher.publish("Emprunt créé pour le livre ID: " + saved.getLivreId());
        return saved;
    }
    
    // PUT mettre à jour un emprunt
    @PutMapping("/{id}")
    public ResponseEntity<Emprunt> updateEmprunt(@PathVariable Long id, @RequestBody Emprunt emprunt) {
        Emprunt updated = service.updateEmprunt(id, emprunt);
        if (updated != null) {
            redisPublisher.publish("Emprunt modifié ID: " + id);
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }
    
    // DELETE supprimer un emprunt
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmprunt(@PathVariable Long id) {
        if (service.deleteEmprunt(id)) {
            redisPublisher.publish("Emprunt supprimé ID: " + id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
