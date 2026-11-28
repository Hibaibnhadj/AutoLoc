package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.MaintenanceDTO;
import java.util.List;

@Mapper
public interface MaintenanceMapper {
    @Mapping(target = "idVehicule", source = "vehicule")
    MaintenanceDTO toDTO(Maintenance maintenance);
    @Mapping(target = "vehicule", source = "idVehicule")
    Maintenance toEntity(MaintenanceDTO maintenanceDTO);
    List<MaintenanceDTO> toDTOList(List<Maintenance> maintenances);
    List<Maintenance> toEntityList(List<MaintenanceDTO> maintenances);
    default Long map(Vehicule vehicule) { return vehicule == null ? null : vehicule.getIdVehicule(); }
    default Vehicule mapVehicule(Long id) {
        if (id == null) return null;
        Vehicule vehicule = new Vehicule();
        vehicule.setIdVehicule(id);
        return vehicule;
    }
}
