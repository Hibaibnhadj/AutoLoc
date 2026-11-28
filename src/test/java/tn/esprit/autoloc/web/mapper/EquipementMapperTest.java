package tn.esprit.autoloc.web.mapper;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.EquipementDTO;
import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class EquipementMapperTest {
    private final EquipementMapper mapper = Mappers.getMapper(EquipementMapper.class);
    @Test void toDTO_mapsFieldsAndVehicleIds() { Equipement e = new Equipement(); Vehicule v = new Vehicule(); v.setIdVehicule(5L); e.setVehicules(Set.of(v)); assertTrue(mapper.toDTO(e).getIdVehicules().contains(5L)); }
    @Test void toEntity_mapsVehicleIds() { EquipementDTO d = new EquipementDTO(); d.setIdVehicules(Set.of(6L)); assertEquals(6L, mapper.toEntity(d).getVehicules().iterator().next().getIdVehicule()); }
    @Test void lists_mapBothWays() { assertEquals(1, mapper.toDTOList(List.of(new Equipement())).size()); assertEquals(1, mapper.toEntityList(List.of(new EquipementDTO())).size()); }
    @Test void nullInput_returnsNull() { assertNull(mapper.toDTO(null)); assertNull(mapper.toEntity(null)); assertNull(mapper.toDTOList(null)); assertNull(mapper.toEntityList(null)); }
}
