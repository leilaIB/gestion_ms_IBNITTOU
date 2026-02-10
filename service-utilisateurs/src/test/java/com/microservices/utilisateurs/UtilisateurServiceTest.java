package com.microservices.utilisateurs;

import com.microservices.utilisateurs.model.Utilisateur;
import com.microservices.utilisateurs.repository.UtilisateurRepository;
import com.microservices.utilisateurs.service.UtilisateurService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UtilisateurServiceTest {
    
    @Mock
    private UtilisateurRepository repository;
    
    @InjectMocks
    private UtilisateurService service;
    
    @Test
    void testGetAllUtilisateurs() {
        List<Utilisateur> utilisateurs = Arrays.asList(
            new Utilisateur("Nom 1", "email1@test.com", "tel1"),
            new Utilisateur("Nom 2", "email2@test.com", "tel2")
        );
        
        when(repository.findAll()).thenReturn(utilisateurs);
        
        List<Utilisateur> result = service.getAllUtilisateurs();
        assertEquals(2, result.size());
        assertEquals("Nom 1", result.get(0).getNom());
    }
    
    @Test
    void testSaveUtilisateur() {
        Utilisateur utilisateur = new Utilisateur("Test", "test@test.com", "123456789");
        when(repository.save(any(Utilisateur.class))).thenReturn(utilisateur);
        
        Utilisateur result = service.saveUtilisateur(utilisateur);
        assertNotNull(result);
        assertEquals("Test", result.getNom());
        verify(repository, times(1)).save(utilisateur);
    }
    
    @Test
    void testUpdateUtilisateur() {
        Utilisateur existingUtilisateur = new Utilisateur("Ancien Nom", "ancien@test.com", "111111111");
        existingUtilisateur.setId(1L);
        
        Utilisateur updatedDetails = new Utilisateur("Nouveau Nom", "nouveau@test.com", "222222222");
        
        when(repository.findById(1L)).thenReturn(Optional.of(existingUtilisateur));
        when(repository.save(any(Utilisateur.class))).thenReturn(updatedDetails);
        
        Utilisateur result = service.updateUtilisateur(1L, updatedDetails);
        
        assertNotNull(result);
        verify(repository, times(1)).save(any(Utilisateur.class));
    }
    
    @Test
    void testDeleteUtilisateur() {
        when(repository.existsById(1L)).thenReturn(true);
        
        boolean result = service.deleteUtilisateur(1L);
        
        assertTrue(result);
        verify(repository, times(1)).deleteById(1L);
    }
}
