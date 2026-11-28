package tn.esprit.autoloc.web.dto;

import lombok.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientDTO {
    private Long idClient;
    @NotBlank(message = "Le nom du client est obligatoire")
    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
    private String nom;
    @NotBlank(message = "Le prénom du client est obligatoire")
    @Size(max = 100, message = "Le prénom ne doit pas dépasser 100 caractères")
    private String prenom;
    @NotBlank(message = "L'adresse e-mail est obligatoire")
    @Email(message = "L'adresse e-mail doit être valide")
    @Size(max = 150, message = "L'adresse e-mail ne doit pas dépasser 150 caractères")
    private String email;
    @NotBlank(message = "Le téléphone du client est obligatoire")
    @Pattern(regexp = "^(?:\\+216)?[245789][0-9]{7}$", message = "Le téléphone doit être un numéro tunisien valide")
    private String telephone;
    @NotBlank(message = "Le numéro de permis est obligatoire")
    @Size(min = 4, max = 30, message = "Le numéro de permis doit contenir entre 4 et 30 caractères")
    private String numPermis;
    @NotNull(message = "La date d'inscription est obligatoire")
    @PastOrPresent(message = "La date d'inscription ne peut pas être dans le futur")
    private LocalDate dateInscription;
}
