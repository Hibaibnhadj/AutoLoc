package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.service.IMaintenanceService;
import tn.esprit.autoloc.web.dto.MaintenanceDTO;
import tn.esprit.autoloc.web.mapper.MaintenanceMapper;
import java.util.List;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MaintenanceController.class)
class MaintenanceControllerTest {
    @Autowired private MockMvc mvc;
    @MockitoBean private IMaintenanceService service;
    @MockitoBean private MaintenanceMapper mapper;
    private final Maintenance entity = new Maintenance();
    private final MaintenanceDTO dto = new MaintenanceDTO();

    @BeforeEach
    void setUp() {
        dto.setIdMaintenance(1L);
        dto.setDescription("Vidange");
        when(service.findAll()).thenReturn(List.of(entity));
        when(mapper.toDTOList(anyList())).thenReturn(List.of(dto));
        when(service.findById(1L)).thenReturn(entity);
        when(mapper.toDTO(entity)).thenReturn(dto);
        when(mapper.toEntity(any(MaintenanceDTO.class))).thenReturn(entity);
        when(service.create(entity)).thenReturn(entity);
        when(service.update(1L, entity)).thenReturn(entity);
    }

    @Test
    void findAll_returnsList() throws Exception {
        mvc.perform(get("/maintenances"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].description").value("Vidange"));
    }

    @Test
    void findById_returnsDto() throws Exception {
        mvc.perform(get("/maintenances/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.description").value("Vidange"));
    }

    @Test
    void create_returnsCreatedDto() throws Exception {
        mvc.perform(post("/maintenances").contentType("application/json").content("{\"dateDebut\": \"2025-01-01\", \"dateFin\": \"2025-01-02\", \"description\": \"Vidange\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.description").value("Vidange"));
    }

    @Test
    void update_returnsUpdatedDto() throws Exception {
        mvc.perform(put("/maintenances/1").contentType("application/json").content("{\"dateDebut\": \"2025-01-01\", \"dateFin\": \"2025-01-02\", \"description\": \"Vidange\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.description").value("Vidange"));
    }

    @Test
    void deleteById_returnsNoContent() throws Exception {
        mvc.perform(delete("/maintenances/1")).andExpect(status().isNoContent());
    }

    @Test
    void findById_unknownId_returnsNotFound() throws Exception {
        when(service.findById(404L)).thenThrow(new tn.esprit.autoloc.exception.ResourceNotFoundException("Maintenance", "404"));
        mvc.perform(get("/maintenances/404"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }
}
