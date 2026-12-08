package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.service.IClientService;
import tn.esprit.autoloc.web.dto.ClientDTO;
import tn.esprit.autoloc.web.mapper.ClientMapper;
import java.util.List;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ClientController.class)
class ClientControllerTest {
    @Autowired private MockMvc mvc;
    @MockitoBean private IClientService service;
    @MockitoBean private ClientMapper mapper;
    private final Client entity = new Client();
    private final ClientDTO dto = new ClientDTO();

    @BeforeEach
    void setUp() {
        dto.setIdClient(1L);
        dto.setEmail("client@test.tn");
        when(service.findAll()).thenReturn(List.of(entity));
        when(mapper.toDTOList(anyList())).thenReturn(List.of(dto));
        when(service.findById(1L)).thenReturn(entity);
        when(mapper.toDTO(entity)).thenReturn(dto);
        when(mapper.toEntity(any(ClientDTO.class))).thenReturn(entity);
        when(service.create(entity)).thenReturn(entity);
        when(service.update(1L, entity)).thenReturn(entity);
    }

    @Test
    void findAll_returnsList() throws Exception {
        mvc.perform(get("/clients"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].email").value("client@test.tn"));
    }

    @Test
    void findById_returnsDto() throws Exception {
        mvc.perform(get("/clients/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("client@test.tn"));
    }

    @Test
    void create_returnsCreatedDto() throws Exception {
        mvc.perform(post("/clients").contentType("application/json").content("{\"nom\": \"Ali\", \"prenom\": \"Ben\", \"email\": \"client@test.tn\", \"telephone\": \"22123456\", \"numPermis\": \"PERM1234\", \"dateInscription\": \"2025-01-01\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("client@test.tn"));
    }

    @Test
    void update_returnsUpdatedDto() throws Exception {
        mvc.perform(put("/clients/1").contentType("application/json").content("{\"nom\": \"Ali\", \"prenom\": \"Ben\", \"email\": \"client@test.tn\", \"telephone\": \"22123456\", \"numPermis\": \"PERM1234\", \"dateInscription\": \"2025-01-01\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("client@test.tn"));
    }

    @Test
    void deleteById_returnsNoContent() throws Exception {
        mvc.perform(delete("/clients/1")).andExpect(status().isNoContent());
    }

    @Test
    void findById_unknownId_returnsNotFound() throws Exception {
        when(service.findById(404L)).thenThrow(new tn.esprit.autoloc.exception.ResourceNotFoundException("Client", "404"));
        mvc.perform(get("/clients/404"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }
}
