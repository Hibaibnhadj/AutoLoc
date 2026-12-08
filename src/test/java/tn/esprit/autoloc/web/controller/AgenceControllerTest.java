package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.service.IAgenceService;
import tn.esprit.autoloc.service.ISimulationService;
import tn.esprit.autoloc.web.dto.AgenceDTO;
import tn.esprit.autoloc.web.mapper.AgenceMapper;
import java.util.List;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AgenceController.class)
class AgenceControllerTest {
    private static final String APPLICATION_JSON = "application/json";
    @Autowired private MockMvc mvc;
    @MockitoBean private IAgenceService service;
    @MockitoBean(name = "simulationConsoleDecorator") private ISimulationService simulationService;
    @MockitoBean private AgenceMapper mapper;
    private final Agence entity = new Agence();
    private final AgenceDTO dto = new AgenceDTO();

    @BeforeEach
    void setUp() {
        dto.setIdAgence(1L);
        dto.setNom("AutoLoc");
        when(service.findAll()).thenReturn(List.of(entity));
        when(mapper.toDTOList(anyList())).thenReturn(List.of(dto));
        when(service.findById(1L)).thenReturn(entity);
        when(mapper.toDTO(entity)).thenReturn(dto);
        when(mapper.toEntity(any(AgenceDTO.class))).thenReturn(entity);
        when(service.create(entity)).thenReturn(entity);
        when(service.update(1L, entity)).thenReturn(entity);
        when(service.updateWithEmployes(1L, entity)).thenReturn(entity);
    }

    @Test void findAll_returnsList() throws Exception {
        mvc.perform(get("/agences")).andExpect(status().isOk()).andExpect(jsonPath("$[0].nom").value("AutoLoc"));
    }

    @Test void findById_returnsDto() throws Exception {
        mvc.perform(get("/agences/1")).andExpect(status().isOk()).andExpect(jsonPath("$.nom").value("AutoLoc"));
    }

    @Test void create_returnsCreatedDto() throws Exception {
        mvc.perform(post("/agences").contentType(APPLICATION_JSON).content("{\"nom\": \"AutoLoc\", \"ville\": \"Tunis\", \"adresse\": \"Rue 1\", \"telephone\": \"22123456\", \"effectif\": 0}"))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.nom").value("AutoLoc"));
    }

    @Test void create_invalidNom_returnsBadRequest() throws Exception {
        mvc.perform(post("/agences").contentType(APPLICATION_JSON).content("{\"nom\": \" \", \"ville\": \"Tunis\", \"adresse\": \"Rue 1\", \"telephone\": \"22123456\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.nom").value("Le nom de l'agence est obligatoire"));
    }

    @Test void update_returnsUpdatedDto() throws Exception {
        mvc.perform(put("/agences/1").contentType(APPLICATION_JSON).content("{\"nom\": \"AutoLoc\", \"ville\": \"Tunis\", \"adresse\": \"Rue 1\", \"telephone\": \"22123456\", \"effectif\": 0}"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.nom").value("AutoLoc"));
    }

    @Test void update_invalidNom_returnsBadRequest() throws Exception {
        mvc.perform(put("/agences/1").contentType(APPLICATION_JSON).content("{\"nom\": \" \", \"ville\": \"Tunis\", \"adresse\": \"Rue 1\", \"telephone\": \"22123456\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.nom").value("Le nom de l'agence est obligatoire"));
    }

    @Test void deleteById_returnsNoContent() throws Exception {
        mvc.perform(delete("/agences/1")).andExpect(status().isNoContent());
    }

    @Test void updateWithEmployes_returnsDto() throws Exception {
        mvc.perform(put("/agences/1/employes").contentType(APPLICATION_JSON).content("{\"nom\": \"AutoLoc\", \"ville\": \"Tunis\", \"adresse\": \"Rue 1\", \"telephone\": \"22123456\", \"effectif\": 0}"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.nom").value("AutoLoc"));
    }

    @Test void simuler_returnsReport() throws Exception {
        when(simulationService.simuler(entity, 2, VehiculeOffre.STANDARD)).thenReturn("Total: 100");
        mvc.perform(get("/agences/1/simulation").param("jours", "2").param("offre", "STANDARD"))
                .andExpect(status().isOk()).andExpect(content().string("Total: 100"));
    }

    @Test void findById_unknownId_returnsNotFound() throws Exception {
        when(service.findById(404L)).thenThrow(new ResourceNotFoundException("Agence", "404"));
        mvc.perform(get("/agences/404")).andExpect(status().isNotFound()).andExpect(jsonPath("$.status").value(404));
    }
}
