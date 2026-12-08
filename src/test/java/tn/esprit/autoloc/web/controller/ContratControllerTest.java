package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.service.IContratService;
import tn.esprit.autoloc.web.dto.ContratDTO;
import tn.esprit.autoloc.web.mapper.ContratMapper;
import java.util.List;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ContratController.class)
class ContratControllerTest {
    @Autowired private MockMvc mvc;
    @MockitoBean private IContratService service;
    @MockitoBean private ContratMapper mapper;
    private final Contrat entity = new Contrat();
    private final ContratDTO dto = new ContratDTO();

    @BeforeEach
    void setUp() {
        dto.setIdContrat(1L);
        dto.setValide(true);
        when(service.findAll()).thenReturn(List.of(entity));
        when(mapper.toDTOList(anyList())).thenReturn(List.of(dto));
        when(service.findById(1L)).thenReturn(entity);
        when(mapper.toDTO(entity)).thenReturn(dto);
        when(mapper.toEntity(any(ContratDTO.class))).thenReturn(entity);
        when(service.create(entity)).thenReturn(entity);
        when(service.update(1L, entity)).thenReturn(entity);
    }

    @Test
    void findAll_returnsList() throws Exception {
        mvc.perform(get("/contrats"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].valide").value(true));
    }

    @Test
    void findById_returnsDto() throws Exception {
        mvc.perform(get("/contrats/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.valide").value(true));
    }

    @Test
    void create_returnsCreatedDto() throws Exception {
        mvc.perform(post("/contrats").contentType("application/json").content("{\"dateSignature\": \"2025-01-01\", \"montantTotal\": 100, \"valide\": true}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.valide").value(true));
    }

    @Test
    void update_returnsUpdatedDto() throws Exception {
        mvc.perform(put("/contrats/1").contentType("application/json").content("{\"dateSignature\": \"2025-01-01\", \"montantTotal\": 100, \"valide\": true}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.valide").value(true));
    }

    @Test
    void deleteById_returnsNoContent() throws Exception {
        mvc.perform(delete("/contrats/1")).andExpect(status().isNoContent());
    }

    @Test
    void findById_unknownId_returnsNotFound() throws Exception {
        when(service.findById(404L)).thenThrow(new tn.esprit.autoloc.exception.ResourceNotFoundException("Contrat", "404"));
        mvc.perform(get("/contrats/404"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }
}
