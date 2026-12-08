package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.dto.AgenceNbVehiculesDTO;

import java.util.List;

public interface IAgenceService extends IGenericService<Agence, Long> {
    boolean hasVehicules(Long id);
    Agence updateWithEmployes(Long id, Agence source);
    Agence findByNom(String nom);
    List<Agence> findByAdresse(String adresse);
    List<AgenceNbVehiculesDTO> findAgencesAvecNbVehicules();
}
