package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.dto.AgenceNbVehiculesDTO;

import java.util.List;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    // Step 3 (JPA keyword): exact name. A List lets the service detect 0 / 1 / many results.
    List<Agence> findByNom(String nom);

    // Step 6 (JPA keyword): part of the address, case-insensitive
    List<Agence> findByAdresseContainingIgnoreCase(String adresse);

    // Step 15 (JPQL): each agence with its number of vehicules (0 included thanks to LEFT JOIN)
    @Query("SELECT new tn.esprit.autoloc.repository.dto.AgenceNbVehiculesDTO(a.idAgence, a.nom, COUNT(v)) "
            + "FROM Agence a LEFT JOIN a.vehicules v "
            + "GROUP BY a.idAgence, a.nom "
            + "ORDER BY a.nom")
    List<AgenceNbVehiculesDTO> findAgencesAvecNbVehicules();
}
