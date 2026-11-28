package tn.esprit.autoloc.web.mapper;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ReservationDTO;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ReservationMapperTest {
    private final ReservationMapper mapper = Mappers.getMapper(ReservationMapper.class);
    @Test void toDTO_mapsContratId() { Reservation r = new Reservation(); Contrat c = new Contrat(); c.setIdContrat(5L); r.setContrat(c); assertEquals(5L, mapper.toDTO(r).getIdContrat()); }
    @Test void toEntity_mapsContratId() { ReservationDTO d = new ReservationDTO(); d.setIdContrat(6L); assertEquals(6L, mapper.toEntity(d).getContrat().getIdContrat()); }
    @Test void lists_mapBothWays() { assertEquals(1, mapper.toDTOList(List.of(new Reservation())).size()); assertEquals(1, mapper.toEntityList(List.of(new ReservationDTO())).size()); }
    @Test void nullInput_returnsNull() { assertNull(mapper.toDTO(null)); assertNull(mapper.toEntity(null)); assertNull(mapper.toDTOList(null)); assertNull(mapper.toEntityList(null)); }
}
