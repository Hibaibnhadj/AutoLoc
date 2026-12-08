package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.web.mapper.VehiculeMapper;
import java.util.List;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(VehiculeController.class)
class VehiculeControllerTest {
    private static final String APPLICATION_JSON = "application/json";
    @Autowired private MockMvc mvc;
    @MockitoBean private IVehiculeService service;
    @MockitoBean private VehiculeMapper mapper;
    private final Vehicule entity = new Vehicule();
    private final VehiculeDTO dto = new VehiculeDTO();

    @BeforeEach
    void setUp() {
        dto.setIdVehicule(1L);
        dto.setImmatriculation("123 تونس 4567");
        when(service.findAll()).thenReturn(List.of(entity));
        when(mapper.toDTOList(anyList())).thenReturn(List.of(dto));
        when(service.findById(1L)).thenReturn(entity);
        when(mapper.toDTO(entity)).thenReturn(dto);
        when(mapper.toEntity(any(VehiculeDTO.class))).thenReturn(entity);
        when(service.create(entity)).thenReturn(entity);
        when(service.update(1L, entity)).thenReturn(entity);
        when(service.disaffecte(1L)).thenReturn(entity);
        when(service.affecte(1L, 2L)).thenReturn(entity);
        when(service.affecteEquipement(1L, 3L)).thenReturn(entity);
    }

    @Test void findAll_returnsList() throws Exception {
        mvc.perform(get("/vehicules")).andExpect(status().isOk()).andExpect(jsonPath("$[0].immatriculation").value("123 تونس 4567"));
    }

    @Test void findById_returnsDto() throws Exception {
        mvc.perform(get("/vehicules/1")).andExpect(status().isOk()).andExpect(jsonPath("$.immatriculation").value("123 تونس 4567"));
    }

    @Test void create_returnsCreatedDto() throws Exception {
        mvc.perform(post("/vehicules").contentType(APPLICATION_JSON).content("{\"immatriculation\": \"123 \u062a\u0648\u0646\u0633 4567\", \"marque\": \"Toyota\", \"modele\": \"Yaris\", \"categorie\": \"ECONOMIQUE\", \"tarifJournalier\": 100, \"statut\": \"DISPONIBLE\"}"))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.immatriculation").value("123 تونس 4567"));
    }

    @Test void create_invalidImmatriculation_returnsBadRequest() throws Exception {
        mvc.perform(post("/vehicules").contentType(APPLICATION_JSON).content("{\"immatriculation\": \"123TU456\", \"marque\": \"Toyota\", \"modele\": \"Yaris\", \"categorie\": \"ECONOMIQUE\", \"tarifJournalier\": 100, \"statut\": \"DISPONIBLE\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.immatriculation").value("L'immatriculation doit respecter le format tunisien (ex. 123 تونس 4567)"));
    }

    @Test void update_returnsUpdatedDto() throws Exception {
        mvc.perform(put("/vehicules/1").contentType(APPLICATION_JSON).content("{\"immatriculation\": \"123 \u062a\u0648\u0646\u0633 4567\", \"marque\": \"Toyota\", \"modele\": \"Yaris\", \"categorie\": \"ECONOMIQUE\", \"tarifJournalier\": 100, \"statut\": \"DISPONIBLE\"}"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.immatriculation").value("123 تونس 4567"));
    }

    @Test void update_invalidImmatriculation_returnsBadRequest() throws Exception {
        mvc.perform(put("/vehicules/1").contentType(APPLICATION_JSON).content("{\"immatriculation\": \"123TU456\", \"marque\": \"Toyota\", \"modele\": \"Yaris\", \"categorie\": \"ECONOMIQUE\", \"tarifJournalier\": 100, \"statut\": \"DISPONIBLE\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.immatriculation").value("L'immatriculation doit respecter le format tunisien (ex. 123 تونس 4567)"));
    }

    @Test void deleteById_returnsNoContent() throws Exception { mvc.perform(delete("/vehicules/1")).andExpect(status().isNoContent()); }

    @Test void disaffecte_returnsDto() throws Exception {
        mvc.perform(put("/vehicules/1/desaffecter")).andExpect(status().isOk()).andExpect(jsonPath("$.idVehicule").value(1));
    }

    @Test void affecte_returnsDto() throws Exception {
        mvc.perform(put("/vehicules/1/affecter/2")).andExpect(status().isOk()).andExpect(jsonPath("$.idVehicule").value(1));
    }

    @Test void affecteEquipement_returnsDto() throws Exception {
        mvc.perform(put("/vehicules/1/equipements/3")).andExpect(status().isOk()).andExpect(jsonPath("$.idVehicule").value(1));
    }

    @Test void findById_unknownId_returnsNotFound() throws Exception {
        when(service.findById(404L)).thenThrow(new ResourceNotFoundException("Vehicule", "404"));
        mvc.perform(get("/vehicules/404")).andExpect(status().isNotFound()).andExpect(jsonPath("$.status").value(404));
    }
}
