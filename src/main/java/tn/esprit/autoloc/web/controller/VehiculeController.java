package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.web.mapper.VehiculeMapper;

import java.math.BigDecimal;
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

    // Step 7: GET /vehicules/tarif?min=100
    @GetMapping("tarif")
    public List<VehiculeDTO> findByTarifMin(@RequestParam BigDecimal min) {
        return mapper.toDTOList(service.findByTarifMin(min));
    }

    // Step 10: GET /vehicules/immatriculation?valeur=123 TUN 4567
    @GetMapping("immatriculation")
    public VehiculeDTO findByImmatriculation(@RequestParam String valeur) {
        return mapper.toDTO(service.findByImmatriculation(valeur));
    }

    // Step 11: GET /vehicules/effectif-agence?min=5
    @GetMapping("effectif-agence")
    public List<VehiculeDTO> findByEffectifAgenceMin(@RequestParam int min) {
        return mapper.toDTOList(service.findByEffectifAgenceMin(min));
    }

    // Step 12: GET /vehicules/marques
    @GetMapping("marques")
    public List<String> findMarques() {
        return service.findMarques();
    }

    // Step 13: GET /vehicules/tarif-superieur-moyenne
    @GetMapping("tarif-superieur-moyenne")
    public List<VehiculeDTO> findTarifSuperieurMoyenne() {
        return mapper.toDTOList(service.findTarifSuperieurMoyenne());
    }

    // Step 16: POST /vehicules/defaut
    @PostMapping("defaut")
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDTO ajouterVehiculeParDefaut() {
        return mapper.toDTO(service.ajouterVehiculeParDefaut());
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
