package com.microservices.livres.service;

import com.microservices.livres.model.Livre;
import com.microservices.livres.repository.LivreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivreService {
    
    @Autowired
    private LivreRepository repository;
    
    // Obtenir tous les livres
    public List<Livre> getAllLivres() {
        return repository.findAll();
    }
    
    // Obtenir un livre par ID
    public Optional<Livre> getLivreById(Long id) {
        return repository.findById(id);
    }
    
    // Sauvegarder un livre
    public Livre saveLivre(Livre livre) {
        return repository.save(livre);
    }
    
    // Mettre à jour un livre
    public Livre updateLivre(Long id, Livre livreDetails) {
        Optional<Livre> optionalLivre = repository.findById(id);
        if (optionalLivre.isPresent()) {
            Livre livre = optionalLivre.get();
            livre.setTitre(livreDetails.getTitre());
            livre.setAuteur(livreDetails.getAuteur());
            livre.setAnnee(livreDetails.getAnnee());
            livre.setIsbn(livreDetails.getIsbn());
            return repository.save(livre);
        }
        return null;
    }
    
    // Supprimer un livre
    public boolean deleteLivre(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
