package tn.esprit.autoloc.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AgenceDTO {

    private Long idAgence;
    @NotBlank(message = "Le nom de l'agence est obligatoire")
    @Size(max = 100, message = "Le nom de l'agence ne doit pas dépasser 100 caractères")
    private String nom;
    @NotBlank(message = "La ville de l'agence est obligatoire")
    @Size(max = 100, message = "La ville ne doit pas dépasser 100 caractères")
    private String ville;
    @NotBlank(message = "L'adresse de l'agence est obligatoire")
    @Size(max = 255, message = "L'adresse ne doit pas dépasser 255 caractères")
    private String adresse;
    @NotBlank(message = "Le téléphone de l'agence est obligatoire")
    @Pattern(regexp = "^(?:\\+216)?[245789][0-9]{7}$", message = "Le téléphone doit être un numéro tunisien valide")
    private String telephone;
    @PositiveOrZero(message = "L'effectif doit être positif ou nul")
    private int effectif;
}
