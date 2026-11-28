package tn.esprit.autoloc.web.mapper;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.MaintenanceDTO;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MaintenanceMapperTest {
    private final MaintenanceMapper mapper = Mappers.getMapper(MaintenanceMapper.class);
    @Test void toDTO_mapsFieldsAndVehicleId() { Maintenance m = new Maintenance(); Vehicule v = new Vehicule(); v.setIdVehicule(5L); m.setVehicule(v); assertEquals(5L, mapper.toDTO(m).getIdVehicule()); }
    @Test void toEntity_mapsVehicleId() { MaintenanceDTO d = new MaintenanceDTO(); d.setIdVehicule(6L); assertEquals(6L, mapper.toEntity(d).getVehicule().getIdVehicule()); }
    @Test void lists_mapBothWays() { assertEquals(1, mapper.toDTOList(List.of(new Maintenance())).size()); assertEquals(1, mapper.toEntityList(List.of(new MaintenanceDTO())).size()); }
    @Test void nullInput_returnsNull() { assertNull(mapper.toDTO(null)); assertNull(mapper.toEntity(null)); assertNull(mapper.toDTOList(null)); assertNull(mapper.toEntityList(null)); }
}
