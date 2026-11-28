package tn.esprit.autoloc.web.dto;

import lombok.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EquipementDTO {
    private Long idEquipement;
    @NotBlank(message = "Le libellé de l'équipement est obligatoire")
    @Size(max = 100, message = "Le libellé ne doit pas dépasser 100 caractères")
    private String libelle;
    @Size(max = 1000, message = "Un équipement ne peut pas référencer plus de 1000 véhicules")
    private Set<@Positive(message = "Chaque identifiant de véhicule doit être positif") Long> idVehicules;
}
