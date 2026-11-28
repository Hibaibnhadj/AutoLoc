package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IEquipementService;
import tn.esprit.autoloc.web.dto.EquipementDTO;
import tn.esprit.autoloc.web.mapper.EquipementMapper;

import java.util.List;

@Tag(name = "Equipements", description = "Gestion des equipements")
@RestController
@RequestMapping("equipements")
@RequiredArgsConstructor
public class EquipementController {
    private final IEquipementService service;
    private final EquipementMapper mapper;

    @Operation(summary = "Lister les equipements")
    @ApiResponse(responseCode = "200", description = "Liste des equipements")
    @GetMapping
    public List<EquipementDTO> findAll() {
        return mapper.toDTOList(service.findAll());
    }

    @Operation(summary = "Consulter un(e) equipement")
            @ApiResponse(responseCode = "200", description = "Equipement trouvé(e)")
            @ApiResponse(responseCode = "404", description = "Equipement introuvable")
    @GetMapping("{id}")
    public EquipementDTO findById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        return mapper.toDTO(service.findById(id));
    }

    @Operation(summary = "Ajouter un(e) equipement")
            @ApiResponse(responseCode = "201", description = "Equipement créé(e)")
            @ApiResponse(responseCode = "400", description = "Données invalides ou identifiant renseigné")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EquipementDTO create(@Valid @RequestBody EquipementDTO equipement) {
        return mapper.toDTO(service.create(mapper.toEntity(equipement)));
    }

    @Operation(summary = "Modifier un(e) equipement")
            @ApiResponse(responseCode = "200", description = "Equipement modifié(e)")
            @ApiResponse(responseCode = "404", description = "Equipement introuvable")
            @ApiResponse(responseCode = "400", description = "Données invalides")
    @PutMapping("{id}")
    public EquipementDTO update(@Parameter(description = "Identifiant") @PathVariable Long id,
                            @Valid @RequestBody EquipementDTO equipement) {
        return mapper.toDTO(service.update(id, mapper.toEntity(equipement)));
    }

    @Operation(summary = "Supprimer un(e) equipement")
            @ApiResponse(responseCode = "204", description = "Equipement supprimé(e)")
            @ApiResponse(responseCode = "404", description = "Equipement introuvable")
    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        service.deleteById(id);
    }
}

