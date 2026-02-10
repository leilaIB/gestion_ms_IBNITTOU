package com.microservices.utilisateurs;

import com.microservices.utilisateurs.controller.UtilisateurController;
import com.microservices.utilisateurs.model.Utilisateur;
import com.microservices.utilisateurs.redis.RedisPublisher;
import com.microservices.utilisateurs.service.UtilisateurService;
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

@WebMvcTest(UtilisateurController.class)
class UtilisateurControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private UtilisateurService service;
    
    @MockBean
    private RedisPublisher publisher;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @Test
    void testGetAllUtilisateurs() throws Exception {
        List<Utilisateur> utilisateurs = Arrays.asList(
            new Utilisateur("Nom 1", "email1@test.com", "tel1"),
            new Utilisateur("Nom 2", "email2@test.com", "tel2")
        );
        
        when(service.getAllUtilisateurs()).thenReturn(utilisateurs);
        
        mockMvc.perform(get("/api/utilisateurs"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(2));
    }
    
    @Test
    void testGetUtilisateurById() throws Exception {
        Utilisateur utilisateur = new Utilisateur("Test User", "test@test.com", "123456789");
        utilisateur.setId(1L);
        
        when(service.getUtilisateurById(1L)).thenReturn(Optional.of(utilisateur));
        
        mockMvc.perform(get("/api/utilisateurs/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.nom").value("Test User"))
            .andExpect(jsonPath("$.email").value("test@test.com"));
    }
    
    @Test
    void testCreateUtilisateur() throws Exception {
        Utilisateur utilisateur = new Utilisateur("Nouvel Utilisateur", "nouveau@test.com", "987654321");
        Utilisateur saved = new Utilisateur("Nouvel Utilisateur", "nouveau@test.com", "987654321");
        saved.setId(1L);
        
        when(service.saveUtilisateur(any(Utilisateur.class))).thenReturn(saved);
        
        mockMvc.perform(post("/api/utilisateurs")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(utilisateur)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.nom").value("Nouvel Utilisateur"));
    }
}
