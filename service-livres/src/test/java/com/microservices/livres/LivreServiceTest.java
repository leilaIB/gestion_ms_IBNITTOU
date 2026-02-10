package com.microservices.livres;

import com.microservices.livres.model.Livre;
import com.microservices.livres.repository.LivreRepository;
import com.microservices.livres.service.LivreService;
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
class LivreServiceTest {
    
    @Mock
    private LivreRepository repository;
    
    @InjectMocks
    private LivreService service;
    
    @Test
    void testGetAllLivres() {
        List<Livre> livres = Arrays.asList(
            new Livre("Titre 1", "Auteur 1", 2020, "ISBN1"),
            new Livre("Titre 2", "Auteur 2", 2021, "ISBN2")
        );
        
        when(repository.findAll()).thenReturn(livres);
        
        List<Livre> result = service.getAllLivres();
        assertEquals(2, result.size());
        assertEquals("Titre 1", result.get(0).getTitre());
    }
    
    @Test
    void testSaveLivre() {
        Livre livre = new Livre("Test", "Test Auteur", 2022, "ISBN123");
        when(repository.save(any(Livre.class))).thenReturn(livre);
        
        Livre result = service.saveLivre(livre);
        assertNotNull(result);
        assertEquals("Test", result.getTitre());
        verify(repository, times(1)).save(livre);
    }
    
    @Test
    void testUpdateLivre() {
        Livre existingLivre = new Livre("Ancien Titre", "Ancien Auteur", 2020, "ISBN123");
        existingLivre.setId(1L);
        
        Livre updatedDetails = new Livre("Nouveau Titre", "Nouveau Auteur", 2023, "ISBN456");
        
        when(repository.findById(1L)).thenReturn(Optional.of(existingLivre));
        when(repository.save(any(Livre.class))).thenReturn(updatedDetails);
        
        Livre result = service.updateLivre(1L, updatedDetails);
        
        assertNotNull(result);
        verify(repository, times(1)).save(any(Livre.class));
    }
    
    @Test
    void testDeleteLivre() {
        when(repository.existsById(1L)).thenReturn(true);
        
        boolean result = service.deleteLivre(1L);
        
        assertTrue(result);
        verify(repository, times(1)).deleteById(1L);
    }
}
