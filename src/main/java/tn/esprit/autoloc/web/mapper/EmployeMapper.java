package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.web.dto.EmployeDTO;
import java.util.List;

@Mapper
public interface EmployeMapper {
    @Mapping(target = "idAgence", source = "agence")
    EmployeDTO toDTO(Employe employe);
    @Mapping(target = "agence", source = "idAgence")
    Employe toEntity(EmployeDTO employeDTO);
    List<EmployeDTO> toDTOList(List<Employe> employes);
    List<Employe> toEntityList(List<EmployeDTO> employes);
    default Long map(Agence agence) { return agence == null ? null : agence.getIdAgence(); }
    default Agence mapAgence(Long id) {
        if (id == null) return null;
        Agence agence = new Agence();
        agence.setIdAgence(id);
        return agence;
    }
}
