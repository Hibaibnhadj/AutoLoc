package tn.esprit.autoloc.domain;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import static org.junit.jupiter.api.Assertions.*;

class DomainEntityCoverageTest {
    @Test void agence_constructor_accessors_andEmployeeHelpers() {
        Agence agence = new Agence(1L, "AutoLoc", "Tunis", "Rue 1", "123", 0, new HashSet<>(), new HashSet<>());
        assertEquals("AutoLoc", agence.getNom());
        agence.setNom("AutoLoc Centre");
        Employe employe = new Employe();
        agence.addEmploye(employe);
        assertSame(agence, employe.getAgence());
        agence.removeEmploye(employe);
        assertNull(employe.getAgence());
        assertEquals("AutoLoc Centre", agence.getNom());
    }

    @Test void client_constructor_and_accessors() {
        Client client = new Client(1L, "Ali", "Ben", "ali@example.tn", "123", "P1", LocalDate.now());
        assertEquals(1L, client.getIdClient());
        client.setEmail("new@example.tn");
        assertEquals("new@example.tn", client.getEmail());
    }

    @Test void contrat_constructor_and_accessors() {
        Contrat contrat = new Contrat(1L, LocalDate.now(), BigDecimal.TEN, true, new HashSet<>(), null);
        assertTrue(contrat.isValide());
        contrat.setMontantTotal(new BigDecimal("12.50"));
        assertEquals(new BigDecimal("12.50"), contrat.getMontantTotal());
    }

    @Test void employe_constructor_and_accessors() {
        Employe employe = new Employe(1L, "Ali", "Ben", RoleEmploye.AGENT, null);
        assertEquals(RoleEmploye.AGENT, employe.getRole());
        employe.setPrenom("Nour");
        assertEquals("Nour", employe.getPrenom());
    }

    @Test void equipement_constructor_and_accessors() {
        Equipement equipement = new Equipement(1L, "GPS", new HashSet<>());
        assertEquals("GPS", equipement.getLibelle());
        equipement.setLibelle("Climatisation");
        assertEquals("Climatisation", equipement.getLibelle());
    }

    @Test void maintenance_constructor_and_accessors() {
        Maintenance maintenance = new Maintenance(1L, LocalDate.now(), LocalDate.now().plusDays(1), "Vidange", null);
        assertEquals("Vidange", maintenance.getDescription());
        maintenance.setDescription("Pneus");
        assertEquals("Pneus", maintenance.getDescription());
    }

    @Test void paiement_constructor_and_accessors() {
        Paiement paiement = new Paiement(1L, BigDecimal.TEN, LocalDate.now(), ModePaiement.CARTE, null);
        assertEquals(ModePaiement.CARTE, paiement.getModePaiement());
        paiement.setMontant(new BigDecimal("15.00"));
        assertEquals(new BigDecimal("15.00"), paiement.getMontant());
    }

    @Test void reservation_constructor_and_accessors() {
        Reservation reservation = new Reservation(1L, LocalDate.now(), LocalDate.now().plusDays(1), StatutReservation.CONFIRMEE, null);
        assertEquals(StatutReservation.CONFIRMEE, reservation.getStatut());
        reservation.setStatut(StatutReservation.ANNULEE);
        assertEquals(StatutReservation.ANNULEE, reservation.getStatut());
    }

    @Test void vehicule_constructor_and_accessors() {
        Vehicule vehicule = new Vehicule(1L, "123TU456", "Toyota", "Yaris", CategorieVehicule.ECONOMIQUE,
                BigDecimal.TEN, StatutVehicule.DISPONIBLE, null, new HashSet<>(), new HashSet<>());
        assertEquals("Toyota", vehicule.getMarque());
        vehicule.setMarque("Renault");
        assertEquals("Renault", vehicule.getMarque());
    }
}
