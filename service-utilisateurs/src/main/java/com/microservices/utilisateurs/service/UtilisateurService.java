package com.microservices.utilisateurs.service;

import com.microservices.utilisateurs.model.Utilisateur;
import com.microservices.utilisateurs.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UtilisateurService {
    
    @Autowired
    private UtilisateurRepository repository;
    
    // Obtenir tous les utilisateurs
    public List<Utilisateur> getAllUtilisateurs() {
        return repository.findAll();
    }
    
    // Obtenir un utilisateur par ID
    public Optional<Utilisateur> getUtilisateurById(Long id) {
        return repository.findById(id);
    }
    
    // Sauvegarder un utilisateur
    public Utilisateur saveUtilisateur(Utilisateur utilisateur) {
        return repository.save(utilisateur);
    }
    
    // Mettre à jour un utilisateur
    public Utilisateur updateUtilisateur(Long id, Utilisateur utilisateurDetails) {
        Optional<Utilisateur> optionalUtilisateur = repository.findById(id);
        if (optionalUtilisateur.isPresent()) {
            Utilisateur utilisateur = optionalUtilisateur.get();
            utilisateur.setNom(utilisateurDetails.getNom());
            utilisateur.setEmail(utilisateurDetails.getEmail());
            utilisateur.setTelephone(utilisateurDetails.getTelephone());
            return repository.save(utilisateur);
        }
        return null;
    }
    
    // Supprimer un utilisateur
    public boolean deleteUtilisateur(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
