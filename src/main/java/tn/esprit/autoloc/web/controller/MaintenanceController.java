package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IMaintenanceService;
import tn.esprit.autoloc.web.dto.MaintenanceDTO;
import tn.esprit.autoloc.web.mapper.MaintenanceMapper;

import java.util.List;

@Tag(name = "Maintenances", description = "Gestion des maintenances")
@RestController
@RequestMapping("maintenances")
@RequiredArgsConstructor
public class MaintenanceController {
    private final IMaintenanceService service;
    private final MaintenanceMapper mapper;

    @Operation(summary = "Lister les maintenances")
    @ApiResponse(responseCode = "200", description = "Liste des maintenances")
    @GetMapping
    public List<MaintenanceDTO> findAll() {
        return mapper.toDTOList(service.findAll());
    }

    @Operation(summary = "Consulter un(e) maintenance")
            @ApiResponse(responseCode = "200", description = "Maintenance trouvé(e)")
            @ApiResponse(responseCode = "404", description = "Maintenance introuvable")
    @GetMapping("{id}")
    public MaintenanceDTO findById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        return mapper.toDTO(service.findById(id));
    }

    @Operation(summary = "Ajouter un(e) maintenance")
            @ApiResponse(responseCode = "201", description = "Maintenance créé(e)")
            @ApiResponse(responseCode = "400", description = "Données invalides ou identifiant renseigné")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MaintenanceDTO create(@Valid @RequestBody MaintenanceDTO maintenance) {
        return mapper.toDTO(service.create(mapper.toEntity(maintenance)));
    }

    @Operation(summary = "Modifier un(e) maintenance")
            @ApiResponse(responseCode = "200", description = "Maintenance modifié(e)")
            @ApiResponse(responseCode = "404", description = "Maintenance introuvable")
            @ApiResponse(responseCode = "400", description = "Données invalides")
    @PutMapping("{id}")
    public MaintenanceDTO update(@Parameter(description = "Identifiant") @PathVariable Long id,
                                 @Valid @RequestBody MaintenanceDTO maintenance) {
        return mapper.toDTO(service.update(id, mapper.toEntity(maintenance)));
    }

    @Operation(summary = "Supprimer un(e) maintenance")
            @ApiResponse(responseCode = "204", description = "Maintenance supprimé(e)")
            @ApiResponse(responseCode = "404", description = "Maintenance introuvable")
    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        service.deleteById(id);
    }
}

