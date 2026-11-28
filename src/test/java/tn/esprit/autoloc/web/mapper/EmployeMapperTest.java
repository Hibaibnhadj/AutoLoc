package tn.esprit.autoloc.web.mapper;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.web.dto.EmployeDTO;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class EmployeMapperTest {
    private final EmployeMapper mapper = Mappers.getMapper(EmployeMapper.class);
    @Test void toDTO_mapsFieldsAndAgenceId() { Employe e = new Employe(); e.setNom("Ali"); Agence a = new Agence(); a.setIdAgence(5L); e.setAgence(a); assertEquals(5L, mapper.toDTO(e).getIdAgence()); }
    @Test void toEntity_mapsFieldsAndAgenceId() { EmployeDTO d = new EmployeDTO(); d.setIdAgence(6L); assertEquals(6L, mapper.toEntity(d).getAgence().getIdAgence()); }
    @Test void lists_mapBothWays() { assertEquals(1, mapper.toDTOList(List.of(new Employe())).size()); assertEquals(1, mapper.toEntityList(List.of(new EmployeDTO())).size()); }
    @Test void nullInput_returnsNull() { assertNull(mapper.toDTO(null)); assertNull(mapper.toEntity(null)); assertNull(mapper.toDTOList(null)); assertNull(mapper.toEntityList(null)); }
}
