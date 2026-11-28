package tn.esprit.autoloc.web.dto;

import lombok.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import tn.esprit.autoloc.domain.StatutReservation;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {
    private Long idReservation;
    @NotNull(message = "La date de début de réservation est obligatoire")
    private LocalDate dateDebut;
    @NotNull(message = "La date de fin de réservation est obligatoire")
    private LocalDate dateFin;
    @NotNull(message = "Le statut de réservation est obligatoire")
    private StatutReservation statut;
    @Positive(message = "L'identifiant du contrat doit être positif")
    private Long idContrat;
}
