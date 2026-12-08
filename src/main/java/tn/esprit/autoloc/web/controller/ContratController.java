package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IContratService;
import tn.esprit.autoloc.web.dto.ContratDTO;
import tn.esprit.autoloc.web.mapper.ContratMapper;

import java.util.List;

@Tag(name = "Contrats", description = "Gestion des contrats")
@RestController
@RequestMapping("contrats")
@RequiredArgsConstructor
public class ContratController {
    private final IContratService service;
    private final ContratMapper mapper;

    @Operation(summary = "Lister les contrats")
    @ApiResponse(responseCode = "200", description = "Liste des contrats")
    @GetMapping
    public List<ContratDTO> findAll() {
        return mapper.toDTOList(service.findAll());
    }

    @Operation(summary = "Lister les contrats signés pendant l'année en cours")
    @GetMapping("annee-en-cours")
    public List<ContratDTO> findContratsAnneeEnCours() {
        return mapper.toDTOList(service.findContratsAnneeEnCours());
    }

    @Operation(summary = "Consulter un(e) contrat")
            @ApiResponse(responseCode = "200", description = "Contrat trouvé(e)")
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    @GetMapping("{id}")
    public ContratDTO findById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        return mapper.toDTO(service.findById(id));
    }

    @Operation(summary = "Ajouter un(e) contrat")
            @ApiResponse(responseCode = "201", description = "Contrat créé(e)")
            @ApiResponse(responseCode = "400", description = "Données invalides ou identifiant renseigné")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContratDTO create(@Valid @RequestBody ContratDTO contrat) {
        return mapper.toDTO(service.create(mapper.toEntity(contrat)));
    }

    @Operation(summary = "Modifier un(e) contrat")
            @ApiResponse(responseCode = "200", description = "Contrat modifié(e)")
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
            @ApiResponse(responseCode = "400", description = "Données invalides")
    @PutMapping("{id}")
    public ContratDTO update(@Parameter(description = "Identifiant") @PathVariable Long id,
                            @Valid @RequestBody ContratDTO contrat) {
        return mapper.toDTO(service.update(id, mapper.toEntity(contrat)));
    }

    @Operation(summary = "Supprimer un(e) contrat")
            @ApiResponse(responseCode = "204", description = "Contrat supprimé(e)")
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        service.deleteById(id);
    }
}

