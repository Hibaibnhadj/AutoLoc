package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.service.IEquipementService;
import tn.esprit.autoloc.web.dto.EquipementDTO;
import tn.esprit.autoloc.web.mapper.EquipementMapper;
import java.util.List;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EquipementController.class)
class EquipementControllerTest {
    @Autowired private MockMvc mvc;
    @MockitoBean private IEquipementService service;
    @MockitoBean private EquipementMapper mapper;
    private final Equipement entity = new Equipement();
    private final EquipementDTO dto = new EquipementDTO();

    @BeforeEach
    void setUp() {
        dto.setIdEquipement(1L);
        dto.setLibelle("GPS");
        when(service.findAll()).thenReturn(List.of(entity));
        when(mapper.toDTOList(anyList())).thenReturn(List.of(dto));
        when(service.findById(1L)).thenReturn(entity);
        when(mapper.toDTO(entity)).thenReturn(dto);
        when(mapper.toEntity(any(EquipementDTO.class))).thenReturn(entity);
        when(service.create(entity)).thenReturn(entity);
        when(service.update(1L, entity)).thenReturn(entity);
    }

    @Test
    void findAll_returnsList() throws Exception {
        mvc.perform(get("/equipements"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].libelle").value("GPS"));
    }

    @Test
    void findById_returnsDto() throws Exception {
        mvc.perform(get("/equipements/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.libelle").value("GPS"));
    }

    @Test
    void create_returnsCreatedDto() throws Exception {
        mvc.perform(post("/equipements").contentType("application/json").content("{\"libelle\": \"GPS\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.libelle").value("GPS"));
    }

    @Test
    void update_returnsUpdatedDto() throws Exception {
        mvc.perform(put("/equipements/1").contentType("application/json").content("{\"libelle\": \"GPS\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.libelle").value("GPS"));
    }

    @Test
    void deleteById_returnsNoContent() throws Exception {
        mvc.perform(delete("/equipements/1")).andExpect(status().isNoContent());
    }

    @Test
    void findById_unknownId_returnsNotFound() throws Exception {
        when(service.findById(404L)).thenThrow(new tn.esprit.autoloc.exception.ResourceNotFoundException("Equipement", "404"));
        mvc.perform(get("/equipements/404"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }
}
