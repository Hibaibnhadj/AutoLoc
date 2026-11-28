package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ContratDTO;
import java.util.List;

@Mapper
public interface ContratMapper {
    @Mapping(target = "idPaiements", source = "paiements")
    @Mapping(target = "idReservation", source = "reservation")
    ContratDTO toDTO(Contrat contrat);

    @Mapping(target = "paiements", source = "idPaiements")
    @Mapping(target = "reservation", source = "idReservation")
    Contrat toEntity(ContratDTO contratDTO);

    List<ContratDTO> toDTOList(List<Contrat> contrats);
    List<Contrat> toEntityList(List<ContratDTO> contrats);

    default Long map(Paiement paiement) { return paiement == null ? null : paiement.getIdPaiement(); }
    default Paiement mapPaiement(Long id) {
        if (id == null) return null;
        Paiement paiement = new Paiement();
        paiement.setIdPaiement(id);
        return paiement;
    }
    default Long map(Reservation reservation) { return reservation == null ? null : reservation.getIdReservation(); }
    default Reservation mapReservation(Long id) {
        if (id == null) return null;
        Reservation reservation = new Reservation();
        reservation.setIdReservation(id);
        return reservation;
    }
}
