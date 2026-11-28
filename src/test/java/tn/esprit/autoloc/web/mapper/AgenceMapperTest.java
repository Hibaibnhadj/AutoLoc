package tn.esprit.autoloc.web.mapper;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.AgenceDTO;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class AgenceMapperTest {
    private final AgenceMapper mapper = Mappers.getMapper(AgenceMapper.class);
    @Test void toDTO_mapsFields() { Agence a = new Agence(); a.setIdAgence(1L); a.setNom("A"); assertEquals("A", mapper.toDTO(a).getNom()); }
    @Test void toEntity_mapsFields() { AgenceDTO d = new AgenceDTO(); d.setIdAgence(2L); d.setVille("Tunis"); assertEquals("Tunis", mapper.toEntity(d).getVille()); }
    @Test void lists_mapBothWays() { assertEquals(1, mapper.toDTOList(List.of(new Agence())).size()); assertEquals(1, mapper.toEntityList(List.of(new AgenceDTO())).size()); }
    @Test void nullInput_returnsNull() { assertNull(mapper.toDTO(null)); assertNull(mapper.toEntity(null)); assertNull(mapper.toDTOList(null)); assertNull(mapper.toEntityList(null)); }
}
