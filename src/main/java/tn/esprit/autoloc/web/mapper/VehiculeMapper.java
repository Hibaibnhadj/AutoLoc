package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import java.util.List;

@Mapper
public interface VehiculeMapper {
    @Mapping(target = "idAgence", source = "agence")
    @Mapping(target = "idMaintenances", source = "maintenances")
    @Mapping(target = "idEquipements", source = "equipements")
    VehiculeDTO toDTO(Vehicule vehicule);
    @Mapping(target = "agence", source = "idAgence")
    @Mapping(target = "maintenances", source = "idMaintenances")
    @Mapping(target = "equipements", source = "idEquipements")
    Vehicule toEntity(VehiculeDTO vehiculeDTO);
    List<VehiculeDTO> toDTOList(List<Vehicule> vehicules);
    List<Vehicule> toEntityList(List<VehiculeDTO> vehicules);
    default Long map(Agence agence) { return agence == null ? null : agence.getIdAgence(); }
    default Agence mapAgence(Long id) {
        if (id == null) return null;
        Agence agence = new Agence();
        agence.setIdAgence(id);
        return agence;
    }
    default Long map(Maintenance maintenance) { return maintenance == null ? null : maintenance.getIdMaintenance(); }
    default Maintenance mapMaintenance(Long id) {
        if (id == null) return null;
        Maintenance maintenance = new Maintenance();
        maintenance.setIdMaintenance(id);
        return maintenance;
    }
    default Long map(Equipement equipement) { return equipement == null ? null : equipement.getIdEquipement(); }
    default Equipement mapEquipement(Long id) {
        if (id == null) return null;
        Equipement equipement = new Equipement();
        equipement.setIdEquipement(id);
        return equipement;
    }
}
