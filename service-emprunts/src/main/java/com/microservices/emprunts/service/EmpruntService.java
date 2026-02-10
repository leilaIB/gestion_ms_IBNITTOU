package com.microservices.emprunts.service;

import com.microservices.emprunts.model.Emprunt;
import com.microservices.emprunts.repository.EmpruntRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpruntService {
    
    @Autowired
    private EmpruntRepository repository;
    
    // Obtenir tous les emprunts
    public List<Emprunt> getAllEmprunts() {
        return repository.findAll();
    }
    
    // Obtenir un emprunt par ID
    public Optional<Emprunt> getEmpruntById(Long id) {
        return repository.findById(id);
    }
    
    // Sauvegarder un emprunt
    public Emprunt saveEmprunt(Emprunt emprunt) {
        return repository.save(emprunt);
    }
    
    // Mettre à jour un emprunt
    public Emprunt updateEmprunt(Long id, Emprunt empruntDetails) {
        Optional<Emprunt> optionalEmprunt = repository.findById(id);
        if (optionalEmprunt.isPresent()) {
            Emprunt emprunt = optionalEmprunt.get();
            emprunt.setLivreId(empruntDetails.getLivreId());
            emprunt.setUserId(empruntDetails.getUserId());
            emprunt.setDateEmprunt(empruntDetails.getDateEmprunt());
            emprunt.setDateRetour(empruntDetails.getDateRetour());
            return repository.save(emprunt);
        }
        return null;
    }
    
    // Supprimer un emprunt
    public boolean deleteEmprunt(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
