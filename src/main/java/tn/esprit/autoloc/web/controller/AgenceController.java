package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.repository.dto.AgenceNbVehiculesDTO;
import tn.esprit.autoloc.service.IAgenceService;
import tn.esprit.autoloc.service.ISimulationService;
import tn.esprit.autoloc.web.dto.AgenceDTO;
import tn.esprit.autoloc.web.mapper.AgenceMapper;


import java.util.List;

@Tag(name = "Agences", description = "Gestion des agences de location")
@RestController
@RequestMapping("agences")
public class AgenceController {
    private final ISimulationService simulationService;
    private final IAgenceService agenceService;
    private final AgenceMapper agenceMapper;

    public AgenceController(@Qualifier("simulationConsoleDecorator") ISimulationService simulationService,
                            IAgenceService agenceService, AgenceMapper agenceMapper) {
        this.simulationService = simulationService;
        this.agenceService = agenceService;
        this.agenceMapper = agenceMapper;
    }

    @Operation(summary = "Lister les agences")
    @ApiResponse(responseCode = "200", description = "Liste des agences")
    @GetMapping
    public List<AgenceDTO> findAll() {
        return agenceMapper.toDTOList(agenceService.findAll());
    }

    @Operation(summary = "Rechercher une agence par nom exact")
    @ApiResponse(responseCode = "200", description = "Agence trouvée")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @ApiResponse(responseCode = "409", description = "Plusieurs agences portent ce nom")
    @GetMapping("nom")
    public AgenceDTO findByNom(@RequestParam String nom) {
        return agenceMapper.toDTO(agenceService.findByNom(nom));
    }

    @Operation(summary = "Rechercher les agences par partie de l'adresse")
    @GetMapping("adresse")
    public List<AgenceDTO> findByAdresse(@RequestParam String adresse) {
        return agenceMapper.toDTOList(agenceService.findByAdresse(adresse));
    }

    @Operation(summary = "Lister les agences avec leur nombre de véhicules")
    @GetMapping("nb-vehicules")
    public List<AgenceNbVehiculesDTO> findAgencesAvecNbVehicules() {
        return agenceService.findAgencesAvecNbVehicules();
    }

    @Operation(summary = "Consulter une agence")
            @ApiResponse(responseCode = "200", description = "Agence trouvée")
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @GetMapping("{id}")
    public AgenceDTO findById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        return agenceMapper.toDTO(agenceService.findById(id));
    }

    @Operation(summary = "Ajouter une agence")
            @ApiResponse(responseCode = "201", description = "Agence créée")
            @ApiResponse(responseCode = "400", description = "Données invalides ou identifiant renseigné")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgenceDTO create(@Valid @RequestBody AgenceDTO agence) {
        return agenceMapper.toDTO(agenceService.create(agenceMapper.toEntity(agence)));
    }

    @Operation(summary = "Modifier une agence")
            @ApiResponse(responseCode = "200", description = "Agence modifiée")
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
            @ApiResponse(responseCode = "400", description = "Données invalides")
    @PutMapping("{id}")
    public AgenceDTO update(@Parameter(description = "Identifiant") @PathVariable Long id,
                            @Valid @RequestBody AgenceDTO agence) {
        return agenceMapper.toDTO(agenceService.update(id, agenceMapper.toEntity(agence)));
    }

    @Operation(summary = "Supprimer une agence")
            @ApiResponse(responseCode = "204", description = "Agence supprimée")
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        agenceService.deleteById(id);
    }

    @PutMapping("{id}/employes")
    public AgenceDTO updateWithEmployes(@PathVariable Long id, @Valid @RequestBody AgenceDTO agence) {
        return agenceMapper.toDTO(agenceService.updateWithEmployes(id, agenceMapper.toEntity(agence)));
    }

    @GetMapping("{id}/simulation")
    public String simuler(@PathVariable Long id,
                          @RequestParam int jours,
                          @RequestParam VehiculeOffre offre) {
        return simulationService.simuler(agenceService.findById(id), jours, offre);
    }
}
