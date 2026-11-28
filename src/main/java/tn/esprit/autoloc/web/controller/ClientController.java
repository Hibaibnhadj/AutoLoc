package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IClientService;
import tn.esprit.autoloc.web.dto.ClientDTO;
import tn.esprit.autoloc.web.mapper.ClientMapper;

import java.util.List;

@Tag(name = "Clients", description = "Gestion des clients")
@RestController
@RequestMapping("clients")
@RequiredArgsConstructor
public class ClientController {
    private final IClientService service;
    private final ClientMapper mapper;

    @Operation(summary = "Lister les clients")
    @ApiResponse(responseCode = "200", description = "Liste des clients")
    @GetMapping
    public List<ClientDTO> findAll() {
        return mapper.toDTOList(service.findAll());
    }

    @Operation(summary = "Consulter un(e) client")
            @ApiResponse(responseCode = "200", description = "Client trouvé(e)")
            @ApiResponse(responseCode = "404", description = "Client introuvable")
    @GetMapping("{id}")
    public ClientDTO findById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        return mapper.toDTO(service.findById(id));
    }

    @Operation(summary = "Ajouter un(e) client")
            @ApiResponse(responseCode = "201", description = "Client créé(e)")
            @ApiResponse(responseCode = "400", description = "Données invalides ou identifiant renseigné")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClientDTO create(@Valid @RequestBody ClientDTO client) {
        return mapper.toDTO(service.create(mapper.toEntity(client)));
    }

    @Operation(summary = "Modifier un(e) client")
            @ApiResponse(responseCode = "200", description = "Client modifié(e)")
            @ApiResponse(responseCode = "404", description = "Client introuvable")
            @ApiResponse(responseCode = "400", description = "Données invalides")
    @PutMapping("{id}")
    public ClientDTO update(@Parameter(description = "Identifiant") @PathVariable Long id,
                            @Valid @RequestBody ClientDTO client) {
        return mapper.toDTO(service.update(id, mapper.toEntity(client)));
    }

    @Operation(summary = "Supprimer un(e) client")
            @ApiResponse(responseCode = "204", description = "Client supprimé(e)")
            @ApiResponse(responseCode = "404", description = "Client introuvable")
    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        service.deleteById(id);
    }
}

