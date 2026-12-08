package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.service.IEmployeService;
import tn.esprit.autoloc.web.dto.EmployeDTO;
import tn.esprit.autoloc.web.mapper.EmployeMapper;
import java.util.List;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeController.class)
class EmployeControllerTest {
    @Autowired private MockMvc mvc;
    @MockitoBean private IEmployeService service;
    @MockitoBean private EmployeMapper mapper;
    private final Employe entity = new Employe();
    private final EmployeDTO dto = new EmployeDTO();

    @BeforeEach
    void setUp() {
        dto.setIdEmploye(1L);
        dto.setNom("Ali");
        when(service.findAll()).thenReturn(List.of(entity));
        when(mapper.toDTOList(anyList())).thenReturn(List.of(dto));
        when(service.findById(1L)).thenReturn(entity);
        when(mapper.toDTO(entity)).thenReturn(dto);
        when(mapper.toEntity(any(EmployeDTO.class))).thenReturn(entity);
        when(service.create(entity)).thenReturn(entity);
        when(service.update(1L, entity)).thenReturn(entity);
    }

    @Test
    void findAll_returnsList() throws Exception {
        mvc.perform(get("/employes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nom").value("Ali"));
    }

    @Test
    void findById_returnsDto() throws Exception {
        mvc.perform(get("/employes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("Ali"));
    }

    @Test
    void create_returnsCreatedDto() throws Exception {
        mvc.perform(post("/employes").contentType("application/json").content("{\"nom\": \"Ali\", \"prenom\": \"Ben\", \"role\": \"AGENT\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nom").value("Ali"));
    }

    @Test
    void update_returnsUpdatedDto() throws Exception {
        mvc.perform(put("/employes/1").contentType("application/json").content("{\"nom\": \"Ali\", \"prenom\": \"Ben\", \"role\": \"AGENT\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("Ali"));
    }

    @Test
    void deleteById_returnsNoContent() throws Exception {
        mvc.perform(delete("/employes/1")).andExpect(status().isNoContent());
    }

    @Test
    void findById_unknownId_returnsNotFound() throws Exception {
        when(service.findById(404L)).thenThrow(new tn.esprit.autoloc.exception.ResourceNotFoundException("Employe", "404"));
        mvc.perform(get("/employes/404"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }
}
