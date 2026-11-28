package tn.esprit.autoloc.web.dto;

import lombok.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import tn.esprit.autoloc.domain.ModePaiement;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaiementDTO {
    private Long idPaiement;
    @NotNull(message = "Le montant du paiement est obligatoire")
    @Positive(message = "Le montant du paiement doit être strictement positif")
    private BigDecimal montant;
    @NotNull(message = "La date du paiement est obligatoire")
    @PastOrPresent(message = "La date du paiement ne peut pas être dans le futur")
    private LocalDate datePaiement;
    @NotNull(message = "Le mode de paiement est obligatoire")
    private ModePaiement modePaiement;
    @Positive(message = "L'identifiant du contrat doit être positif")
    private Long idContrat;
}
