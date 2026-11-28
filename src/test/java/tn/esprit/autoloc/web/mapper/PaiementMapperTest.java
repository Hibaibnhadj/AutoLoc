package tn.esprit.autoloc.web.mapper;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.web.dto.PaiementDTO;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PaiementMapperTest {
    private final PaiementMapper mapper = Mappers.getMapper(PaiementMapper.class);
    @Test void toDTO_mapsContratId() { Paiement p = new Paiement(); Contrat c = new Contrat(); c.setIdContrat(5L); p.setContrat(c); assertEquals(5L, mapper.toDTO(p).getIdContrat()); }
    @Test void toEntity_mapsContratId() { PaiementDTO d = new PaiementDTO(); d.setIdContrat(6L); assertEquals(6L, mapper.toEntity(d).getContrat().getIdContrat()); }
    @Test void lists_mapBothWays() { assertEquals(1, mapper.toDTOList(List.of(new Paiement())).size()); assertEquals(1, mapper.toEntityList(List.of(new PaiementDTO())).size()); }
    @Test void nullInput_returnsNull() { assertNull(mapper.toDTO(null)); assertNull(mapper.toEntity(null)); assertNull(mapper.toDTOList(null)); assertNull(mapper.toEntityList(null)); }
}
