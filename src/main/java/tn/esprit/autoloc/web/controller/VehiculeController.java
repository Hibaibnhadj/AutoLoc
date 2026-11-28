package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.web.mapper.VehiculeMapper;

import java.util.List;

@Tag(name = "Vehicules", description = "Gestion des vehicules")
@RestController
@RequestMapping("vehicules")
@RequiredArgsConstructor
public class VehiculeController {
    private final IVehiculeService service;
    private final VehiculeMapper mapper;

    @GetMapping
    public List<VehiculeDTO> findAll() {
        return mapper.toDTOList(service.findAll());
    }

    @GetMapping("{id}")
    public VehiculeDTO findById(@PathVariable Long id) {
        return mapper.toDTO(service.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDTO create(@Valid @RequestBody VehiculeDTO vehicule) {
        return mapper.toDTO(service.create(mapper.toEntity(vehicule)));
    }

    @PutMapping("{id}")
    public VehiculeDTO update(@PathVariable Long id, @Valid @RequestBody VehiculeDTO vehicule) {
        return mapper.toDTO(service.update(id, mapper.toEntity(vehicule)));
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        service.deleteById(id);
    }

    @PutMapping("{id}/desaffecter")
    public VehiculeDTO disaffecte(@PathVariable Long id) {
        return mapper.toDTO(service.disaffecte(id));
    }

    @PutMapping("{idVehicule}/affecter/{idAgence}")
    public VehiculeDTO affecte(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return mapper.toDTO(service.affecte(idVehicule, idAgence));

    }

    @PutMapping("{idVehicule}/equipements/{idEquipement}")
    public VehiculeDTO affecteEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return mapper.toDTO(service.affecteEquipement(idVehicule, idEquipement));
    }

}
