package tn.esprit.autoloc.web.dto;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.domain.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;
import java.util.function.Consumer;
import static org.junit.jupiter.api.Assertions.*;

class DtoValidationTest {
    private Validator validator;

    @BeforeEach
    void setUp() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
    }

    @Test
    void agence_validAndInvalidFields() {
        AgenceDTO valid = agence(a -> { });
        assertValid(valid);
        assertMessage(agence(a -> a.setNom(" ")), "nom", "Le nom de l'agence est obligatoire");
        assertMessage(agence(a -> a.setNom("x".repeat(101))), "nom", "Le nom de l'agence ne doit pas dépasser 100 caractères");
        assertMessage(agence(a -> a.setVille(" ")), "ville", "La ville de l'agence est obligatoire");
        assertMessage(agence(a -> a.setAdresse(" ")), "adresse", "L'adresse de l'agence est obligatoire");
        assertMessage(agence(a -> a.setTelephone("123")), "telephone", "Le téléphone doit être un numéro tunisien valide");
        assertMessage(agence(a -> a.setTelephone("")), "telephone", "Le téléphone de l'agence est obligatoire");
        assertMessage(agence(a -> a.setEffectif(-1)), "effectif", "L'effectif doit être positif ou nul");
    }

    @Test
    void client_validAndInvalidFields() {
        assertValid(client(c -> { }));
        assertMessage(client(c -> c.setNom(" ")), "nom", "Le nom du client est obligatoire");
        assertMessage(client(c -> c.setPrenom(" ")), "prenom", "Le prénom du client est obligatoire");
        assertMessage(client(c -> c.setEmail("not-an-email")), "email", "L'adresse e-mail doit être valide");
        assertMessage(client(c -> c.setTelephone("123")), "telephone", "Le téléphone doit être un numéro tunisien valide");
        assertMessage(client(c -> c.setNumPermis("abc")), "numPermis", "Le numéro de permis doit contenir entre 4 et 30 caractères");
        assertMessage(client(c -> c.setDateInscription(LocalDate.now().plusDays(1))), "dateInscription", "La date d'inscription ne peut pas être dans le futur");
    }

    @Test
    void contrat_validAndInvalidFields() {
        assertValid(contrat(c -> { }));
        assertMessage(contrat(c -> c.setDateSignature(null)), "dateSignature", "La date de signature est obligatoire");
        assertMessage(contrat(c -> c.setDateSignature(LocalDate.now().plusDays(1))), "dateSignature", "La date de signature ne peut pas être dans le futur");
        assertMessage(contrat(c -> c.setMontantTotal(BigDecimal.ZERO)), "montantTotal", "Le montant total doit être strictement positif");
        assertMessage(contrat(c -> c.setIdReservation(0L)), "idReservation", "L'identifiant de réservation doit être positif");
        assertMessage(contrat(c -> c.setIdPaiements(Set.of(0L))), "idPaiements", "Chaque identifiant de paiement doit être positif");
    }

    @Test
    void employe_validAndInvalidFields() {
        assertValid(employe(e -> { }));
        assertMessage(employe(e -> e.setNom(" ")), "nom", "Le nom de l'employé est obligatoire");
        assertMessage(employe(e -> e.setPrenom(" ")), "prenom", "Le prénom de l'employé est obligatoire");
        assertMessage(employe(e -> e.setRole(null)), "role", "Le rôle de l'employé est obligatoire");
        assertMessage(employe(e -> e.setIdAgence(0L)), "idAgence", "L'identifiant de l'agence doit être positif");
    }

    @Test
    void equipement_validAndInvalidFields() {
        assertValid(equipement(e -> { }));
        assertMessage(equipement(e -> e.setLibelle(" ")), "libelle", "Le libellé de l'équipement est obligatoire");
        assertMessage(equipement(e -> e.setLibelle("x".repeat(101))), "libelle", "Le libellé ne doit pas dépasser 100 caractères");
        assertMessage(equipement(e -> e.setIdVehicules(Set.of(0L))), "idVehicules", "Chaque identifiant de véhicule doit être positif");
    }

    @Test
    void maintenance_validAndInvalidFields() {
        assertValid(maintenance(m -> { }));
        assertMessage(maintenance(m -> m.setDateDebut(null)), "dateDebut", "La date de début de maintenance est obligatoire");
        assertMessage(maintenance(m -> m.setDateFin(null)), "dateFin", "La date de fin de maintenance est obligatoire");
        assertMessage(maintenance(m -> m.setDescription(" ")), "description", "La description de la maintenance est obligatoire");
        assertMessage(maintenance(m -> m.setIdVehicule(0L)), "idVehicule", "L'identifiant du véhicule doit être positif");
    }

    @Test
    void paiement_validAndInvalidFields() {
        assertValid(paiement(p -> { }));
        assertMessage(paiement(p -> p.setMontant(BigDecimal.ZERO)), "montant", "Le montant du paiement doit être strictement positif");
        assertMessage(paiement(p -> p.setDatePaiement(LocalDate.now().plusDays(1))), "datePaiement", "La date du paiement ne peut pas être dans le futur");
        assertMessage(paiement(p -> p.setModePaiement(null)), "modePaiement", "Le mode de paiement est obligatoire");
        assertMessage(paiement(p -> p.setIdContrat(0L)), "idContrat", "L'identifiant du contrat doit être positif");
    }

    @Test
    void reservation_validAndInvalidFields() {
        assertValid(reservation(r -> { }));
        assertMessage(reservation(r -> r.setDateDebut(null)), "dateDebut", "La date de début de réservation est obligatoire");
        assertMessage(reservation(r -> r.setDateFin(null)), "dateFin", "La date de fin de réservation est obligatoire");
        assertMessage(reservation(r -> r.setStatut(null)), "statut", "Le statut de réservation est obligatoire");
        assertMessage(reservation(r -> r.setIdContrat(0L)), "idContrat", "L'identifiant du contrat doit être positif");
    }

    @Test
    void vehicule_validAndInvalidFields() {
        assertValid(vehicule(v -> { }));
        assertMessage(vehicule(v -> v.setImmatriculation(" ")), "immatriculation", "L'immatriculation est obligatoire");
        assertMessage(vehicule(v -> v.setImmatriculation("123TU456")), "immatriculation", "L'immatriculation doit respecter le format tunisien (ex. 123 تونس 4567)");
        assertMessage(vehicule(v -> v.setMarque(" ")), "marque", "La marque est obligatoire");
        assertMessage(vehicule(v -> v.setModele(" ")), "modele", "Le modèle est obligatoire");
        assertMessage(vehicule(v -> v.setCategorie(null)), "categorie", "La catégorie du véhicule est obligatoire");
        assertMessage(vehicule(v -> v.setTarifJournalier(BigDecimal.ZERO)), "tarifJournalier", "Le tarif journalier doit être strictement positif");
        assertMessage(vehicule(v -> v.setStatut(null)), "statut", "Le statut du véhicule est obligatoire");
        assertMessage(vehicule(v -> v.setIdAgence(0L)), "idAgence", "L'identifiant de l'agence doit être positif");
        assertMessage(vehicule(v -> v.setIdMaintenances(Set.of(0L))), "idMaintenances", "Chaque identifiant de maintenance doit être positif");
        assertMessage(vehicule(v -> v.setIdEquipements(Set.of(0L))), "idEquipements", "Chaque identifiant d'équipement doit être positif");
    }

    private void assertValid(Object dto) {
        assertTrue(validator.validate(dto).isEmpty());
    }

    private void assertMessage(Object dto, String field, String message) {
        assertTrue(validator.validate(dto).stream().anyMatch(v -> v.getPropertyPath().toString().startsWith(field)
                && v.getMessage().equals(message)), field + " should have message: " + message);
    }

    private AgenceDTO agence(Consumer<AgenceDTO> change) {
        AgenceDTO dto = new AgenceDTO(); dto.setNom("AutoLoc"); dto.setVille("Tunis"); dto.setAdresse("Rue 1"); dto.setTelephone("22123456"); dto.setEffectif(0); change.accept(dto); return dto;
    }
    private ClientDTO client(Consumer<ClientDTO> change) {
        ClientDTO dto = new ClientDTO(); dto.setNom("Ali"); dto.setPrenom("Ben"); dto.setEmail("ali@example.tn"); dto.setTelephone("22123456"); dto.setNumPermis("PERM1234"); dto.setDateInscription(LocalDate.now().minusDays(1)); change.accept(dto); return dto;
    }
    private ContratDTO contrat(Consumer<ContratDTO> change) {
        ContratDTO dto = new ContratDTO(); dto.setDateSignature(LocalDate.now().minusDays(1)); dto.setMontantTotal(BigDecimal.TEN); dto.setIdPaiements(Set.of(1L)); dto.setIdReservation(2L); change.accept(dto); return dto;
    }
    private EmployeDTO employe(Consumer<EmployeDTO> change) {
        EmployeDTO dto = new EmployeDTO(); dto.setNom("Ali"); dto.setPrenom("Ben"); dto.setRole(RoleEmploye.AGENT); dto.setIdAgence(1L); change.accept(dto); return dto;
    }
    private EquipementDTO equipement(Consumer<EquipementDTO> change) {
        EquipementDTO dto = new EquipementDTO(); dto.setLibelle("GPS"); dto.setIdVehicules(Set.of(1L)); change.accept(dto); return dto;
    }
    private MaintenanceDTO maintenance(Consumer<MaintenanceDTO> change) {
        MaintenanceDTO dto = new MaintenanceDTO(); dto.setDateDebut(LocalDate.now()); dto.setDateFin(LocalDate.now().plusDays(1)); dto.setDescription("Vidange"); dto.setIdVehicule(1L); change.accept(dto); return dto;
    }
    private PaiementDTO paiement(Consumer<PaiementDTO> change) {
        PaiementDTO dto = new PaiementDTO(); dto.setMontant(BigDecimal.TEN); dto.setDatePaiement(LocalDate.now()); dto.setModePaiement(ModePaiement.CARTE); dto.setIdContrat(1L); change.accept(dto); return dto;
    }
    private ReservationDTO reservation(Consumer<ReservationDTO> change) {
        ReservationDTO dto = new ReservationDTO(); dto.setDateDebut(LocalDate.now()); dto.setDateFin(LocalDate.now().plusDays(1)); dto.setStatut(StatutReservation.CONFIRMEE); dto.setIdContrat(1L); change.accept(dto); return dto;
    }
    private VehiculeDTO vehicule(Consumer<VehiculeDTO> change) {
        VehiculeDTO dto = new VehiculeDTO(); dto.setImmatriculation("123 تونس 4567"); dto.setMarque("Toyota"); dto.setModele("Yaris"); dto.setCategorie(CategorieVehicule.ECONOMIQUE); dto.setTarifJournalier(BigDecimal.TEN); dto.setStatut(StatutVehicule.DISPONIBLE); dto.setIdAgence(1L); dto.setIdMaintenances(Set.of(1L)); dto.setIdEquipements(Set.of(2L)); change.accept(dto); return dto;
    }
}
