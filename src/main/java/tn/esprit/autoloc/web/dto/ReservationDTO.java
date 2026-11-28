package tn.esprit.autoloc.web.dto;

import lombok.*;
import tn.esprit.autoloc.domain.StatutReservation;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {
    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;
    private Long idContrat;
}
