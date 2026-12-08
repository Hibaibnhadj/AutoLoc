package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.service.IPaiementService;
import tn.esprit.autoloc.web.dto.PaiementDTO;
import tn.esprit.autoloc.web.mapper.PaiementMapper;
import java.util.List;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PaiementController.class)
class PaiementControllerTest {
    @Autowired private MockMvc mvc;
    @MockitoBean private IPaiementService service;
    @MockitoBean private PaiementMapper mapper;
    private final Paiement entity = new Paiement();
    private final PaiementDTO dto = new PaiementDTO();

    @BeforeEach
    void setUp() {
        dto.setIdPaiement(1L);
        dto.setMontant(new java.math.BigDecimal("25.50"));
        when(service.findAll()).thenReturn(List.of(entity));
        when(mapper.toDTOList(anyList())).thenReturn(List.of(dto));
        when(service.findById(1L)).thenReturn(entity);
        when(mapper.toDTO(entity)).thenReturn(dto);
    }

    @Test void findAll_returnsList() throws Exception {
        mvc.perform(get("/paiements")).andExpect(status().isOk()).andExpect(jsonPath("$[0].montant").value(25.5));
    }

    @Test void findById_returnsDto() throws Exception {
        mvc.perform(get("/paiements/1")).andExpect(status().isOk()).andExpect(jsonPath("$.montant").value(25.5));
    }

    @Test void findById_unknownId_returnsNotFound() throws Exception {
        when(service.findById(404L)).thenThrow(new ResourceNotFoundException("Paiement", "404"));
        mvc.perform(get("/paiements/404")).andExpect(status().isNotFound()).andExpect(jsonPath("$.status").value(404));
    }

}
