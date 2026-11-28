package tn.esprit.autoloc.web.dto;

import lombok.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import java.math.BigDecimal;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehiculeDTO {
    private Long idVehicule;
    @NotBlank(message = "L'immatriculation est obligatoire")
    @Pattern(regexp = "^[0-9]{1,3}\\s(?:تونس|TUN)\\s[0-9]{1,4}$", message = "L'immatriculation doit respecter le format tunisien (ex. 123 تونس 4567)")
    private String immatriculation;
    @NotBlank(message = "La marque est obligatoire")
    @Size(max = 50, message = "La marque ne doit pas dépasser 50 caractères")
    private String marque;
    @NotBlank(message = "Le modèle est obligatoire")
    @Size(max = 50, message = "Le modèle ne doit pas dépasser 50 caractères")
    private String modele;
    @NotNull(message = "La catégorie du véhicule est obligatoire")
    private CategorieVehicule categorie;
    @NotNull(message = "Le tarif journalier est obligatoire")
    @Positive(message = "Le tarif journalier doit être strictement positif")
    private BigDecimal tarifJournalier;
    @NotNull(message = "Le statut du véhicule est obligatoire")
    private StatutVehicule statut;
    @Positive(message = "L'identifiant de l'agence doit être positif")
    private Long idAgence;
    @Size(max = 1000, message = "Un véhicule ne peut pas référencer plus de 1000 maintenances")
    private Set<@Positive(message = "Chaque identifiant de maintenance doit être positif") Long> idMaintenances;
    @Size(max = 1000, message = "Un véhicule ne peut pas référencer plus de 1000 équipements")
    private Set<@Positive(message = "Chaque identifiant d'équipement doit être positif") Long> idEquipements;
}
