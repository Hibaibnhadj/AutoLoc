package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.calcul.IOffreStrategy;
import tn.esprit.autoloc.calcul.LongueDureeOffre;
import tn.esprit.autoloc.calcul.StandardOffre;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.calcul.WeekendOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VehiculeServiceImplTest {

    @Mock
    private IVehiculeRepository vehiculeRepository;

    @Mock
    private IAgenceRepository agenceRepository;

    @Mock
    private IEquipementRepository equipementRepository;

    private VehiculeServiceImpl service;

    @BeforeEach
    void setUp() {
        Map<String, IOffreStrategy> strategies = new HashMap<>();
        strategies.put("standard", new StandardOffre());
        strategies.put("weekend", new WeekendOffre());
        strategies.put("longueDuree", new LongueDureeOffre());
        service = new VehiculeServiceImpl(
                vehiculeRepository,
                strategies,
                agenceRepository,
                equipementRepository
        );
    }

    @Test
    @DisplayName("Vérifier un véhicule valide")
    void check_validVehicule_returnsTrue() {
        Vehicule vehicule = validVehicule(null);

        assertTrue(service.check(vehicule, true));
    }

    @Test
    @DisplayName("Refuser une immatriculation nulle")
    void check_nullImmatriculation_returnsFalse() {
        Vehicule vehicule = validVehicule(null);
        vehicule.setImmatriculation(null);

        assertFalse(service.check(vehicule, true));
    }

    @Test
    @DisplayName("Refuser une immatriculation vide")
    void check_emptyImmatriculation_returnsFalse() {
        Vehicule vehicule = validVehicule(null);
        vehicule.setImmatriculation("");

        assertFalse(service.check(vehicule, true));
    }

    @Test
    @DisplayName("Refuser une marque nulle")
    void check_nullMarque_returnsFalse() {
        Vehicule vehicule = validVehicule(null);
        vehicule.setMarque(null);

        assertFalse(service.check(vehicule, true));
    }

    @Test
    @DisplayName("Refuser une marque vide")
    void check_emptyMarque_returnsFalse() {
        Vehicule vehicule = validVehicule(null);
        vehicule.setMarque("");

        assertFalse(service.check(vehicule, true));
    }

    @Test
    @DisplayName("Refuser un modèle nul")
    void check_nullModele_returnsFalse() {
        Vehicule vehicule = validVehicule(null);
        vehicule.setModele(null);

        assertFalse(service.check(vehicule, true));
    }

    @Test
    @DisplayName("Refuser un modèle vide")
    void check_emptyModele_returnsFalse() {
        Vehicule vehicule = validVehicule(null);
        vehicule.setModele("");

        assertFalse(service.check(vehicule, true));
    }

    @Test
    @DisplayName("Calculer le tarif standard")
    void calculTarif_standard_returnsExpectedAmount() {
        Vehicule vehicule = validVehicule(null);

        double total = service.calculTarif(vehicule, 3, VehiculeOffre.STANDARD);

        assertEquals(300.0, total, 0.0001);
    }

    @Test
    @DisplayName("Calculer le tarif weekend")
    void calculTarif_weekend_returnsExpectedAmount() {
        Vehicule vehicule = validVehicule(null);

        double total = service.calculTarif(vehicule, 3, VehiculeOffre.WEEKEND);

        assertEquals(240.0, total, 0.0001);
    }

    @Test
    @DisplayName("Calculer le tarif longue durée avec remise supplémentaire")
    void calculTarif_longueDuree_returnsExpectedAmount() {
        Vehicule vehicule = validVehicule(null);
        vehicule.setTarifJournalier(new BigDecimal("1000.00"));

        double total = service.calculTarif(vehicule, 3, VehiculeOffre.LONGUE_DUREE);

        assertEquals(2137.5, total, 0.0001);
    }

    @Test
    @DisplayName("Désaffecter un véhicule")
    void disaffecte_existingVehicule_clearsAgenceAndSaves() {
        Long id = 1L;
        Vehicule vehicule = validVehicule(id);
        vehicule.setAgence(new Agence());
        when(vehiculeRepository.findById(id)).thenReturn(Optional.of(vehicule));
        when(vehiculeRepository.save(vehicule)).thenReturn(vehicule);

        Vehicule result = service.disaffecte(id);

        assertSame(vehicule, result);
        assertNull(vehicule.getAgence());
        verify(vehiculeRepository).save(vehicule);
    }

    @Test
    @DisplayName("Refuser la désaffectation d'un véhicule inconnu")
    void disaffecte_unknownId_throwsResourceNotFoundException() {
        Long id = 99L;
        when(vehiculeRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.disaffecte(id));
        verify(vehiculeRepository, never()).save(any(Vehicule.class));
    }

    @Test
    @DisplayName("Affecter un véhicule à une agence")
    void affecte_existingIds_assignsAgenceAndSaves() {
        Long vehiculeId = 1L;
        Long agenceId = 2L;
        Vehicule vehicule = validVehicule(vehiculeId);
        Agence agence = new Agence();
        when(vehiculeRepository.findById(vehiculeId)).thenReturn(Optional.of(vehicule));
        when(agenceRepository.findById(agenceId)).thenReturn(Optional.of(agence));
        when(vehiculeRepository.save(vehicule)).thenReturn(vehicule);

        Vehicule result = service.affecte(vehiculeId, agenceId);

        assertSame(vehicule, result);
        assertSame(agence, vehicule.getAgence());
        verify(vehiculeRepository).save(vehicule);
    }

    @Test
    @DisplayName("Refuser l'affectation d'un véhicule inconnu")
    void affecte_unknownVehiculeId_throwsResourceNotFoundException() {
        Long vehiculeId = 99L;
        when(vehiculeRepository.findById(vehiculeId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.affecte(vehiculeId, 1L));
    }

    @Test
    @DisplayName("Refuser l'affectation à une agence inconnue")
    void affecte_unknownAgenceId_throwsResourceNotFoundException() {
        Long vehiculeId = 1L;
        Long agenceId = 99L;
        Vehicule vehicule = validVehicule(vehiculeId);
        when(vehiculeRepository.findById(vehiculeId)).thenReturn(Optional.of(vehicule));
        when(agenceRepository.findById(agenceId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.affecte(vehiculeId, agenceId));
        verify(vehiculeRepository, never()).save(any(Vehicule.class));
    }

    @Test
    @DisplayName("Associer un véhicule à un équipement")
    void affecteEquipement_existingIds_addsVehiculeAndSavesEquipement() {
        Long vehiculeId = 1L;
        Long equipementId = 2L;
        Vehicule vehicule = validVehicule(vehiculeId);
        Equipement equipement = new Equipement();
        when(vehiculeRepository.findById(vehiculeId)).thenReturn(Optional.of(vehicule));
        when(equipementRepository.findById(equipementId)).thenReturn(Optional.of(equipement));
        when(equipementRepository.save(equipement)).thenReturn(equipement);

        Vehicule result = service.affecteEquipement(vehiculeId, equipementId);

        assertSame(vehicule, result);
        assertTrue(equipement.getVehicules().contains(vehicule));
        verify(equipementRepository).save(equipement);
    }

    @Test
    @DisplayName("Refuser un équipement inconnu")
    void affecteEquipement_unknownEquipementId_throwsResourceNotFoundException() {
        Long vehiculeId = 1L;
        Long equipementId = 99L;
        when(vehiculeRepository.findById(vehiculeId))
                .thenReturn(Optional.of(validVehicule(vehiculeId)));
        when(equipementRepository.findById(equipementId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> service.affecteEquipement(vehiculeId, equipementId));
        verify(equipementRepository, never()).save(any(Equipement.class));
    }

    @Test
    @DisplayName("Créer un véhicule valide")
    void create_validVehicule_savesVehicle() {
        Vehicule vehicule = validVehicule(null);
        when(vehiculeRepository.save(vehicule)).thenReturn(vehicule);

        Vehicule result = service.create(vehicule);

        assertSame(vehicule, result);
        verify(vehiculeRepository).save(vehicule);
    }

    @Test
    @DisplayName("Modifier un véhicule existant")
    void update_existingVehicule_copiesFieldsAndSaves() {
        Long id = 1L;
        Vehicule existing = validVehicule(id);
        Vehicule source = validVehicule(null);
        source.setImmatriculation("NEW-123");
        source.setMarque("Renault");
        source.setModele("Clio");
        source.setTarifJournalier(new BigDecimal("150.00"));
        when(vehiculeRepository.findById(id)).thenReturn(Optional.of(existing));
        when(vehiculeRepository.save(existing)).thenReturn(existing);

        Vehicule result = service.update(id, source);

        assertSame(existing, result);
        assertEquals("NEW-123", existing.getImmatriculation());
        assertEquals("Renault", existing.getMarque());
        assertEquals("Clio", existing.getModele());
        assertEquals(new BigDecimal("150.00"), existing.getTarifJournalier());
        verify(vehiculeRepository).save(existing);
    }

    @Test
    @DisplayName("Trouver un véhicule par son identifiant")
    void findById_existingId_returnsVehicule() {
        Long id = 1L;
        Vehicule vehicule = validVehicule(id);
        when(vehiculeRepository.findById(id)).thenReturn(Optional.of(vehicule));

        Vehicule result = service.findById(id);

        assertSame(vehicule, result);
    }

    @Test
    @DisplayName("Refuser un identifiant de véhicule inconnu")
    void findById_unknownId_throwsResourceNotFoundException() {
        Long id = 99L;
        when(vehiculeRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(id));
    }

    @Test
    @DisplayName("Lister les véhicules")
    void findAll_existingVehicules_returnsAll() {
        List<Vehicule> vehicules = List.of(validVehicule(1L), validVehicule(2L));
        when(vehiculeRepository.findAll()).thenReturn(vehicules);

        List<Vehicule> result = service.findAll();

        assertEquals(vehicules, result);
    }

    @Test
    @DisplayName("Supprimer un véhicule existant")
    void deleteById_existingId_deletesVehicule() {
        Long id = 1L;
        when(vehiculeRepository.existsById(id)).thenReturn(true);

        service.deleteById(id);

        verify(vehiculeRepository).deleteById(id);
    }

    private Vehicule validVehicule(Long id) {
        Vehicule vehicule = new Vehicule();
        vehicule.setIdVehicule(id);
        vehicule.setImmatriculation("ABC-123");
        vehicule.setMarque("Toyota");
        vehicule.setModele("Corolla");
        vehicule.setTarifJournalier(new BigDecimal("100.00"));
        return vehicule;
    }
}
