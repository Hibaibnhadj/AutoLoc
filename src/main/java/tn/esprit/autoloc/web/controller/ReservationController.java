package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IReservationService;
import tn.esprit.autoloc.web.dto.ReservationDTO;
import tn.esprit.autoloc.web.mapper.ReservationMapper;

import java.util.List;

@Tag(name = "Reservations", description = "Gestion des reservations")
@RestController
@RequestMapping("reservations")
@RequiredArgsConstructor
public class ReservationController {
    private final IReservationService service;
    private final ReservationMapper mapper;

    @Operation(summary = "Lister les reservations")
    @ApiResponse(responseCode = "200", description = "Liste des reservations")
    @GetMapping
    public List<ReservationDTO> findAll() {
        return mapper.toDTOList(service.findAll());
    }

    @Operation(summary = "Consulter un(e) reservation")
            @ApiResponse(responseCode = "200", description = "Reservation trouvé(e)")
            @ApiResponse(responseCode = "404", description = "Reservation introuvable")
    @GetMapping("{id}")
    public ReservationDTO findById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        return mapper.toDTO(service.findById(id));
    }

    @Operation(summary = "Ajouter un(e) reservation")
            @ApiResponse(responseCode = "201", description = "Reservation créé(e)")
            @ApiResponse(responseCode = "400", description = "Données invalides ou identifiant renseigné")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationDTO create(@Valid @RequestBody ReservationDTO reservation) {
        return mapper.toDTO(service.create(mapper.toEntity(reservation)));
    }

    @Operation(summary = "Modifier un(e) reservation")
            @ApiResponse(responseCode = "200", description = "Reservation modifié(e)")
            @ApiResponse(responseCode = "404", description = "Reservation introuvable")
            @ApiResponse(responseCode = "400", description = "Données invalides")
    @PutMapping("{id}")
    public ReservationDTO update(@Parameter(description = "Identifiant") @PathVariable Long id,
                                 @Valid @RequestBody ReservationDTO reservation) {
        return mapper.toDTO(service.update(id, mapper.toEntity(reservation)));
    }

    @Operation(summary = "Supprimer un(e) reservation")
            @ApiResponse(responseCode = "204", description = "Reservation supprimé(e)")
            @ApiResponse(responseCode = "404", description = "Reservation introuvable")
    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        service.deleteById(id);
    }
}

