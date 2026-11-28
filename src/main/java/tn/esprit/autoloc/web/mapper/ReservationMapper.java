package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ReservationDTO;
import java.util.List;

@Mapper
public interface ReservationMapper {
    @Mapping(target = "idContrat", source = "contrat")
    ReservationDTO toDTO(Reservation reservation);
    @Mapping(target = "contrat", source = "idContrat")
    Reservation toEntity(ReservationDTO reservationDTO);
    List<ReservationDTO> toDTOList(List<Reservation> reservations);
    List<Reservation> toEntityList(List<ReservationDTO> reservations);
    default Long map(Contrat contrat) { return contrat == null ? null : contrat.getIdContrat(); }
    default Contrat mapContrat(Long id) {
        if (id == null) return null;
        Contrat contrat = new Contrat();
        contrat.setIdContrat(id);
        return contrat;
    }
}
