package tn.esprit.autoloc.web.dto;

import lombok.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContratDTO {
    private Long idContrat;
    @NotNull(message = "La date de signature est obligatoire")
    @PastOrPresent(message = "La date de signature ne peut pas être dans le futur")
    private LocalDate dateSignature;
    @NotNull(message = "Le montant total est obligatoire")
    @Positive(message = "Le montant total doit être strictement positif")
    private BigDecimal montantTotal;
    private boolean valide;
    @Size(max = 100, message = "Un contrat ne peut pas référencer plus de 100 paiements")
    private Set<@Positive(message = "Chaque identifiant de paiement doit être positif") Long> idPaiements;
    @Positive(message = "L'identifiant de réservation doit être positif")
    private Long idReservation;
}
