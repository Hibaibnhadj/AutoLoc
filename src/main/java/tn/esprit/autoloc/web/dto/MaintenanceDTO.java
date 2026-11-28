package tn.esprit.autoloc.web.dto;

import lombok.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MaintenanceDTO {
    private Long idMaintenance;
    @NotNull(message = "La date de début de maintenance est obligatoire")
    private LocalDate dateDebut;
    @NotNull(message = "La date de fin de maintenance est obligatoire")
    private LocalDate dateFin;
    @NotBlank(message = "La description de la maintenance est obligatoire")
    @Size(max = 1000, message = "La description ne doit pas dépasser 1000 caractères")
    private String description;
    @Positive(message = "L'identifiant du véhicule doit être positif")
    private Long idVehicule;
}
