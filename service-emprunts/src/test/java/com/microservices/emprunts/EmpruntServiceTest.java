package com.microservices.emprunts;

import com.microservices.emprunts.model.Emprunt;
import com.microservices.emprunts.repository.EmpruntRepository;
import com.microservices.emprunts.service.EmpruntService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmpruntServiceTest {
    
    @Mock
    private EmpruntRepository repository;
    
    @InjectMocks
    private EmpruntService service;
    
    @Test
    void testGetAllEmprunts() {
        List<Emprunt> emprunts = Arrays.asList(
            new Emprunt(1L, 1L, LocalDate.now(), LocalDate.now().plusWeeks(2)),
            new Emprunt(2L, 2L, LocalDate.now(), LocalDate.now().plusWeeks(2))
        );
        
        when(repository.findAll()).thenReturn(emprunts);
        
        List<Emprunt> result = service.getAllEmprunts();
        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).getLivreId());
    }
    
    @Test
    void testSaveEmprunt() {
        Emprunt emprunt = new Emprunt(1L, 1L, LocalDate.now(), LocalDate.now().plusWeeks(2));
        when(repository.save(any(Emprunt.class))).thenReturn(emprunt);
        
        Emprunt result = service.saveEmprunt(emprunt);
        assertNotNull(result);
        assertEquals(1L, result.getLivreId());
        verify(repository, times(1)).save(emprunt);
    }
    
    @Test
    void testUpdateEmprunt() {
        Emprunt existingEmprunt = new Emprunt(1L, 1L, LocalDate.now(), LocalDate.now().plusWeeks(2));
        existingEmprunt.setId(1L);
        
        Emprunt updatedDetails = new Emprunt(2L, 2L, LocalDate.now(), LocalDate.now().plusWeeks(3));
        
        when(repository.findById(1L)).thenReturn(Optional.of(existingEmprunt));
        when(repository.save(any(Emprunt.class))).thenReturn(updatedDetails);
        
        Emprunt result = service.updateEmprunt(1L, updatedDetails);
        
        assertNotNull(result);
        verify(repository, times(1)).save(any(Emprunt.class));
    }
    
    @Test
    void testDeleteEmprunt() {
        when(repository.existsById(1L)).thenReturn(true);
        
        boolean result = service.deleteEmprunt(1L);
        
        assertTrue(result);
        verify(repository, times(1)).deleteById(1L);
    }
}
