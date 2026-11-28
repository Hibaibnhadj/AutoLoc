package tn.esprit.autoloc.web.dto;

import lombok.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import tn.esprit.autoloc.domain.RoleEmploye;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeDTO {
    private Long idEmploye;
    @NotBlank(message = "Le nom de l'employé est obligatoire")
    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
    private String nom;
    @NotBlank(message = "Le prénom de l'employé est obligatoire")
    @Size(max = 100, message = "Le prénom ne doit pas dépasser 100 caractères")
    private String prenom;
    @NotNull(message = "Le rôle de l'employé est obligatoire")
    private RoleEmploye role;
    @Positive(message = "L'identifiant de l'agence doit être positif")
    private Long idAgence;
}
