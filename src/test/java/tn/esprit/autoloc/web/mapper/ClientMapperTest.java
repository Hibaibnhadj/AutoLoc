package tn.esprit.autoloc.web.mapper;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.web.dto.ClientDTO;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ClientMapperTest {
    private final ClientMapper mapper = Mappers.getMapper(ClientMapper.class);
    @Test void toDTO_mapsFields() { Client c = new Client(); c.setIdClient(1L); c.setEmail("x@y.tn"); assertEquals("x@y.tn", mapper.toDTO(c).getEmail()); }
    @Test void toEntity_mapsFields() { ClientDTO d = new ClientDTO(); d.setIdClient(2L); d.setNom("Ali"); assertEquals("Ali", mapper.toEntity(d).getNom()); }
    @Test void lists_mapBothWays() { assertEquals(1, mapper.toDTOList(List.of(new Client())).size()); assertEquals(1, mapper.toEntityList(List.of(new ClientDTO())).size()); }
    @Test void nullInput_returnsNull() { assertNull(mapper.toDTO(null)); assertNull(mapper.toEntity(null)); assertNull(mapper.toDTOList(null)); assertNull(mapper.toEntityList(null)); }
}
