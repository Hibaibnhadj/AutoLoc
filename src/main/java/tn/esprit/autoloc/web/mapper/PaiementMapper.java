package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.web.dto.PaiementDTO;
import java.util.List;

@Mapper
public interface PaiementMapper {
    @Mapping(target = "idContrat", source = "contrat")
    PaiementDTO toDTO(Paiement paiement);
    @Mapping(target = "contrat", source = "idContrat")
    Paiement toEntity(PaiementDTO paiementDTO);
    List<PaiementDTO> toDTOList(List<Paiement> paiements);
    List<Paiement> toEntityList(List<PaiementDTO> paiements);
    default Long map(Contrat contrat) { return contrat == null ? null : contrat.getIdContrat(); }
    default Contrat mapContrat(Long id) {
        if (id == null) return null;
        Contrat contrat = new Contrat();
        contrat.setIdContrat(id);
        return contrat;
    }
}
