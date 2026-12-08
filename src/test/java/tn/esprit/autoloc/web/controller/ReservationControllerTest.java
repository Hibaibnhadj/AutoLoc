package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.service.IReservationService;
import tn.esprit.autoloc.web.dto.ReservationDTO;
import tn.esprit.autoloc.web.mapper.ReservationMapper;
import java.util.List;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ReservationController.class)
class ReservationControllerTest {
    @Autowired private MockMvc mvc;
    @MockitoBean private IReservationService service;
    @MockitoBean private ReservationMapper mapper;
    private final Reservation entity = new Reservation();
    private final ReservationDTO dto = new ReservationDTO();

    @BeforeEach
    void setUp() {
        dto.setIdReservation(1L);
        dto.setStatut(tn.esprit.autoloc.domain.StatutReservation.EN_ATTENTE);
        when(service.findAll()).thenReturn(List.of(entity));
        when(mapper.toDTOList(anyList())).thenReturn(List.of(dto));
        when(service.findById(1L)).thenReturn(entity);
        when(mapper.toDTO(entity)).thenReturn(dto);
        when(mapper.toEntity(any(ReservationDTO.class))).thenReturn(entity);
        when(service.create(entity)).thenReturn(entity);
        when(service.update(1L, entity)).thenReturn(entity);
    }

    @Test
    void findAll_returnsList() throws Exception {
        mvc.perform(get("/reservations"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].statut").value("EN_ATTENTE"));
    }

    @Test
    void findById_returnsDto() throws Exception {
        mvc.perform(get("/reservations/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.statut").value("EN_ATTENTE"));
    }

    @Test
    void create_returnsCreatedDto() throws Exception {
        mvc.perform(post("/reservations").contentType("application/json").content("{\"dateDebut\": \"2026-12-01\", \"dateFin\": \"2026-12-02\", \"statut\": \"EN_ATTENTE\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.statut").value("EN_ATTENTE"));
    }

    @Test
    void update_returnsUpdatedDto() throws Exception {
        mvc.perform(put("/reservations/1").contentType("application/json").content("{\"dateDebut\": \"2026-12-01\", \"dateFin\": \"2026-12-02\", \"statut\": \"EN_ATTENTE\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.statut").value("EN_ATTENTE"));
    }

    @Test
    void deleteById_returnsNoContent() throws Exception {
        mvc.perform(delete("/reservations/1")).andExpect(status().isNoContent());
    }

    @Test
    void findById_unknownId_returnsNotFound() throws Exception {
        when(service.findById(404L)).thenThrow(new tn.esprit.autoloc.exception.ResourceNotFoundException("Reservation", "404"));
        mvc.perform(get("/reservations/404"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }
}
