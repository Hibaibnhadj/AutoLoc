package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    // The mapper reads maintenances and equipements (LAZY) after the transaction is closed
    // (open-in-view=false), so they are loaded together with the vehicule via @EntityGraph.

    @Override
    @EntityGraph(attributePaths = {"maintenances", "equipements"})
    List<Vehicule> findAll();

    @Override
    @EntityGraph(attributePaths = {"maintenances", "equipements"})
    Optional<Vehicule> findById(Long id);

    // Step 7 (JPA keyword): tarif >= value, sorted from highest to lowest
    @EntityGraph(attributePaths = {"maintenances", "equipements"})
    List<Vehicule> findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(BigDecimal tarif);

    // Step 10 (JPQL): vehicule by immatriculation
    @EntityGraph(attributePaths = {"maintenances", "equipements"})
    @Query("SELECT v FROM Vehicule v WHERE v.immatriculation = :immatriculation")
    Optional<Vehicule> rechercherParImmatriculation(@Param("immatriculation") String immatriculation);

    // Step 11 (JPQL): vehicules whose agence has effectif >= n
    @EntityGraph(attributePaths = {"maintenances", "equipements"})
    @Query("SELECT v FROM Vehicule v WHERE v.agence.effectif >= :effectif")
    List<Vehicule> rechercherParEffectifAgenceMin(@Param("effectif") int effectif);

    // Step 12 (JPQL): list of distinct brands
    @Query("SELECT DISTINCT v.marque FROM Vehicule v ORDER BY v.marque")
    List<String> listerMarques();

    // Step 13 (JPQL): tarif above the average, sorted from highest to lowest
    @EntityGraph(attributePaths = {"maintenances", "equipements"})
    @Query("SELECT v FROM Vehicule v "
            + "WHERE v.tarifJournalier > (SELECT AVG(v2.tarifJournalier) FROM Vehicule v2) "
            + "ORDER BY v.tarifJournalier DESC")
    List<Vehicule> rechercherTarifSuperieurMoyenne();
}