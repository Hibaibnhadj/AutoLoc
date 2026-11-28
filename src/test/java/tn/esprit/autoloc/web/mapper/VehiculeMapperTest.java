package tn.esprit.autoloc.web.mapper;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class VehiculeMapperTest {
    private final VehiculeMapper mapper = Mappers.getMapper(VehiculeMapper.class);
    @Test void toDTO_mapsRelationIds() { Vehicule v = new Vehicule(); Agence a = new Agence(); a.setIdAgence(1L); v.setAgence(a); Maintenance m = new Maintenance(); m.setIdMaintenance(2L); v.setMaintenances(Set.of(m)); Equipement e = new Equipement(); e.setIdEquipement(3L); v.setEquipements(Set.of(e)); VehiculeDTO d = mapper.toDTO(v); assertEquals(1L, d.getIdAgence()); assertTrue(d.getIdMaintenances().contains(2L)); assertTrue(d.getIdEquipements().contains(3L)); }
    @Test void toEntity_mapsRelationIds() { VehiculeDTO d = new VehiculeDTO(); d.setIdAgence(1L); d.setIdMaintenances(Set.of(2L)); d.setIdEquipements(Set.of(3L)); Vehicule v = mapper.toEntity(d); assertEquals(1L, v.getAgence().getIdAgence()); assertEquals(2L, v.getMaintenances().iterator().next().getIdMaintenance()); assertEquals(3L, v.getEquipements().iterator().next().getIdEquipement()); }
    @Test void lists_mapBothWays() { assertEquals(1, mapper.toDTOList(List.of(new Vehicule())).size()); assertEquals(1, mapper.toEntityList(List.of(new VehiculeDTO())).size()); }
    @Test void nullInput_returnsNull() { assertNull(mapper.toDTO(null)); assertNull(mapper.toEntity(null)); assertNull(mapper.toDTOList(null)); assertNull(mapper.toEntityList(null)); }
}
