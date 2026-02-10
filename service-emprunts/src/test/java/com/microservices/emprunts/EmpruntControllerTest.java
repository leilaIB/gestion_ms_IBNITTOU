package com.microservices.emprunts;

import com.microservices.emprunts.controller.EmpruntController;
import com.microservices.emprunts.model.Emprunt;
import com.microservices.emprunts.redis.RedisPublisher;
import com.microservices.emprunts.service.EmpruntService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmpruntController.class)
class EmpruntControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private EmpruntService service;
    
    @MockBean
    private RedisPublisher publisher;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @Test
    void testGetAllEmprunts() throws Exception {
        List<Emprunt> emprunts = Arrays.asList(
            new Emprunt(1L, 1L, LocalDate.now(), LocalDate.now().plusWeeks(2)),
            new Emprunt(2L, 2L, LocalDate.now(), LocalDate.now().plusWeeks(2))
        );
        
        when(service.getAllEmprunts()).thenReturn(emprunts);
        
        mockMvc.perform(get("/api/emprunts"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(2));
    }
    
    @Test
    void testGetEmpruntById() throws Exception {
        Emprunt emprunt = new Emprunt(1L, 1L, LocalDate.now(), LocalDate.now().plusWeeks(2));
        emprunt.setId(1L);
        
        when(service.getEmpruntById(1L)).thenReturn(Optional.of(emprunt));
        
        mockMvc.perform(get("/api/emprunts/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.livreId").value(1))
            .andExpect(jsonPath("$.userId").value(1));
    }
    
    @Test
    void testCreateEmprunt() throws Exception {
        Emprunt emprunt = new Emprunt(1L, 1L, LocalDate.now(), LocalDate.now().plusWeeks(2));
        Emprunt saved = new Emprunt(1L, 1L, LocalDate.now(), LocalDate.now().plusWeeks(2));
        saved.setId(1L);
        
        when(service.saveEmprunt(any(Emprunt.class))).thenReturn(saved);
        
        mockMvc.perform(post("/api/emprunts")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(emprunt)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.livreId").value(1));
    }
}
