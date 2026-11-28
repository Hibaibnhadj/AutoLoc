package tn.esprit.autoloc.web.dto;

import lombok.*;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EquipementDTO {
    private Long idEquipement;
    private String libelle;
    private Set<Long> idVehicules;
}
