package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.EquipementDTO;
import java.util.List;

@Mapper
public interface EquipementMapper {
    @Mapping(target = "idVehicules", source = "vehicules")
    EquipementDTO toDTO(Equipement equipement);
    @Mapping(target = "vehicules", source = "idVehicules")
    Equipement toEntity(EquipementDTO equipementDTO);
    List<EquipementDTO> toDTOList(List<Equipement> equipements);
    List<Equipement> toEntityList(List<EquipementDTO> equipements);
    default Long map(Vehicule vehicule) { return vehicule == null ? null : vehicule.getIdVehicule(); }
    default Vehicule mapVehicule(Long id) {
        if (id == null) return null;
        Vehicule vehicule = new Vehicule();
        vehicule.setIdVehicule(id);
        return vehicule;
    }
}
