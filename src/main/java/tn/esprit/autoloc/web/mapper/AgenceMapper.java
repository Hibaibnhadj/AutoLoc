package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.AgenceDTO;

import java.util.List;

@Mapper
public interface AgenceMapper {

    AgenceDTO toDTO(Agence agence);

    @Mapping(target = "vehicules", ignore = true)
    @Mapping(target = "employes", ignore = true)
    Agence toEntity(AgenceDTO agenceDTO);

    List<AgenceDTO> toDTOList(List<Agence> agences);

    List<Agence> toEntityList(List<AgenceDTO> agences);
}
