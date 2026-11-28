package tn.esprit.autoloc.web.mapper;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ContratDTO;
import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class ContratMapperTest {
    private final ContratMapper mapper = Mappers.getMapper(ContratMapper.class);
    @Test void toDTO_mapsFieldsAndIds() { Contrat c = new Contrat(); c.setIdContrat(1L); Reservation r = new Reservation(); r.setIdReservation(3L); c.setReservation(r); Paiement p = new Paiement(); p.setIdPaiement(4L); c.setPaiements(Set.of(p)); assertEquals(3L, mapper.toDTO(c).getIdReservation()); assertTrue(mapper.toDTO(c).getIdPaiements().contains(4L)); }
    @Test void toEntity_mapsFieldsAndIds() { ContratDTO d = new ContratDTO(); d.setIdContrat(2L); d.setIdReservation(3L); d.setIdPaiements(Set.of(4L)); assertEquals(3L, mapper.toEntity(d).getReservation().getIdReservation()); assertEquals(4L, mapper.toEntity(d).getPaiements().iterator().next().getIdPaiement()); }
    @Test void lists_mapBothWays() { assertEquals(1, mapper.toDTOList(List.of(new Contrat())).size()); assertEquals(1, mapper.toEntityList(List.of(new ContratDTO())).size()); }
    @Test void nullInput_returnsNull() { assertNull(mapper.toDTO(null)); assertNull(mapper.toEntity(null)); assertNull(mapper.toDTOList(null)); assertNull(mapper.toEntityList(null)); }
}
