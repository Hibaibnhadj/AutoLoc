package tn.esprit.autoloc.repository.dto;

// Step 14: projection DTO (agence + number of its vehicules), filled by a JPQL constructor expression
public record AgenceNbVehiculesDTO(Long idAgence, String nom, Long nbVehicules) {
}
