package com.microservices.livres;

import com.microservices.livres.controller.LivreController;
import com.microservices.livres.model.Livre;
import com.microservices.livres.redis.RedisPublisher;
import com.microservices.livres.service.LivreService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(LivreController.class)
class LivreControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private LivreService service;
    
    @MockBean
    private RedisPublisher publisher;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @Test
    void testGetAllLivres() throws Exception {
        List<Livre> livres = Arrays.asList(
            new Livre("Titre 1", "Auteur 1", 2020, "ISBN1"),
            new Livre("Titre 2", "Auteur 2", 2021, "ISBN2")
        );
        
        when(service.getAllLivres()).thenReturn(livres);
        
        mockMvc.perform(get("/api/livres"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(2));
    }
    
    @Test
    void testGetLivreById() throws Exception {
        Livre livre = new Livre("Titre Test", "Auteur Test", 2022, "ISBN123");
        livre.setId(1L);
        
        when(service.getLivreById(1L)).thenReturn(Optional.of(livre));
        
        mockMvc.perform(get("/api/livres/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.titre").value("Titre Test"))
            .andExpect(jsonPath("$.auteur").value("Auteur Test"));
    }
    
    @Test
    void testCreateLivre() throws Exception {
        Livre livre = new Livre("Nouveau Livre", "Nouvel Auteur", 2023, "ISBN456");
        Livre saved = new Livre("Nouveau Livre", "Nouvel Auteur", 2023, "ISBN456");
        saved.setId(1L);
        
        when(service.saveLivre(any(Livre.class))).thenReturn(saved);
        
        mockMvc.perform(post("/api/livres")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(livre)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.titre").value("Nouveau Livre"));
    }
}
