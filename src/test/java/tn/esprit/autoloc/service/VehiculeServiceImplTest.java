package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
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

    @ParameterizedTest
    @DisplayName("Refuser une valeur nulle ou vide pour les champs obligatoires")
    @CsvSource(value = {
            "immatriculation,NULL",
            "immatriculation,''",
            "marque,NULL",
            "marque,''",
            "modele,NULL",
            "modele,''"
    }, nullValues = "NULL")
    void check_nullOrEmptyRequiredField_returnsFalse(String field, String value) {
        Vehicule vehicule = validVehicule(null);
        setStringField(vehicule, field, value);

        assertFalse(service.check(vehicule, true));
    }

    @ParameterizedTest
    @DisplayName("Refuser les champs obligatoires composés d'espaces")
    @CsvSource({
            "immatriculation,' '",
            "marque,' '",
            "modele,' '"
    })
    void check_whitespaceRequiredField_returnsFalse(String field, String value) {
        Vehicule vehicule = validVehicule(null);
        setStringField(vehicule, field, value);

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
    @DisplayName("Refuser une offre nulle")
    void calculTarif_nullOffre_throwsNullPointerException() {
        Vehicule vehicule = validVehicule(null);

        assertThrows(NullPointerException.class, () -> service.calculTarif(vehicule, 3, null));
    }

    @Test
    @DisplayName("Retourner zéro pour une durée nulle")
    void calculTarif_zeroDays_returnsZero() {
        Vehicule vehicule = validVehicule(null);

        double total = service.calculTarif(vehicule, 0, VehiculeOffre.STANDARD);

        assertEquals(0.0, total, 0.0001);
    }

    @Test
    @DisplayName("Calculer un tarif négatif pour un nombre négatif de jours")
    void calculTarif_negativeDays_returnsNegativeAmount() {
        Vehicule vehicule = validVehicule(null);

        double total = service.calculTarif(vehicule, -2, VehiculeOffre.STANDARD);

        assertEquals(-200.0, total, 0.0001);
    }

    @Test
    @DisplayName("Désaffecter un véhicule existant")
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
    @DisplayName("Traiter zéro comme identifiant de véhicule inconnu")
    void disaffecte_zeroId_throwsResourceNotFoundException() {
        when(vehiculeRepository.findById(0L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.disaffecte(0L));
    }

    @Test
    @DisplayName("Affecter un véhicule à une agence existante")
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
    @DisplayName("Traiter zéro comme identifiant d'agence inconnu")
    void affecte_zeroAgenceId_throwsResourceNotFoundException() {
        Vehicule vehicule = validVehicule(1L);
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(vehicule));
        when(agenceRepository.findById(0L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.affecte(1L, 0L));
    }

    @Test
    @DisplayName("Associer un véhicule à un équipement existant")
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
    @DisplayName("Refuser l'association à un équipement inconnu")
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
    @DisplayName("Refuser l'association d'un véhicule inconnu")
    void affecteEquipement_unknownVehiculeId_throwsResourceNotFoundException() {
        when(vehiculeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.affecteEquipement(99L, 1L));
        verify(equipementRepository, never()).findById(any());
    }

    @Test
    @DisplayName("Traiter zéro comme identifiant d'équipement inconnu")
    void affecteEquipement_zeroEquipementId_throwsResourceNotFoundException() {
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(validVehicule(1L)));
        when(equipementRepository.findById(0L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.affecteEquipement(1L, 0L));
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
    @DisplayName("Refuser la création d'un véhicule avec identifiant")
    void create_existingId_throwsIllegalArgumentException() {
        Vehicule vehicule = validVehicule(1L);

        assertThrows(IllegalArgumentException.class, () -> service.create(vehicule));
        verify(vehiculeRepository, never()).save(any(Vehicule.class));
    }

    @Test
    @DisplayName("Refuser la création avec immatriculation vide")
    void create_emptyImmatriculation_throwsIllegalArgumentException() {
        Vehicule vehicule = validVehicule(null);
        vehicule.setImmatriculation("");

        assertThrows(IllegalArgumentException.class, () -> service.create(vehicule));
    }

    @Test
    @DisplayName("Refuser zéro comme identifiant lors de la création")
    void create_zeroId_throwsIllegalArgumentException() {
        Vehicule vehicule = validVehicule(0L);

        assertThrows(IllegalArgumentException.class, () -> service.create(vehicule));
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
    @DisplayName("Refuser la modification d'un véhicule inconnu")
    void update_unknownId_throwsResourceNotFoundException() {
        when(vehiculeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> service.update(99L, validVehicule(null)));
    }

    @Test
    @DisplayName("Refuser une modification avec immatriculation vide")
    void update_emptyImmatriculation_throwsIllegalArgumentException() {
        Vehicule source = validVehicule(null);
        source.setImmatriculation("");
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(validVehicule(1L)));

        assertThrows(IllegalArgumentException.class, () -> service.update(1L, source));
    }

    @Test
    @DisplayName("Traiter zéro comme identifiant de véhicule inconnu lors de la modification")
    void update_zeroId_throwsResourceNotFoundException() {
        when(vehiculeRepository.findById(0L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> service.update(0L, validVehicule(null)));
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
        when(vehiculeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(99L));
    }

    @Test
    @DisplayName("Traiter zéro comme identifiant de véhicule inconnu")
    void findById_zeroId_throwsResourceNotFoundException() {
        when(vehiculeRepository.findById(0L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(0L));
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
    @DisplayName("Retourner une liste vide lorsqu'il n'y a aucun véhicule")
    void findAll_noVehicules_returnsEmptyList() {
        when(vehiculeRepository.findAll()).thenReturn(List.of());

        List<Vehicule> result = service.findAll();

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Propager une erreur lors du chargement de tous les véhicules")
    void findAll_repositoryFailure_throwsException() {
        when(vehiculeRepository.findAll()).thenThrow(new IllegalStateException("repository failure"));

        assertThrows(IllegalStateException.class, () -> service.findAll());
    }

    @Test
    @DisplayName("Supprimer un véhicule existant")
    void deleteById_existingId_deletesVehicule() {
        Long id = 1L;
        when(vehiculeRepository.existsById(id)).thenReturn(true);

        service.deleteById(id);

        verify(vehiculeRepository).deleteById(id);
    }

    @Test
    @DisplayName("Refuser la suppression d'un véhicule inconnu")
    void deleteById_unknownId_throwsResourceNotFoundException() {
        when(vehiculeRepository.existsById(99L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> service.deleteById(99L));
        verify(vehiculeRepository, never()).deleteById(any());
    }

    @Test
    @DisplayName("Traiter zéro comme identifiant de véhicule inconnu lors de la suppression")
    void deleteById_zeroId_throwsResourceNotFoundException() {
        when(vehiculeRepository.existsById(0L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> service.deleteById(0L));
    }

    private void setStringField(Vehicule vehicule, String field, String value) {
        switch (field) {
            case "immatriculation" -> vehicule.setImmatriculation(value);
            case "marque" -> vehicule.setMarque(value);
            case "modele" -> vehicule.setModele(value);
            default -> throw new IllegalArgumentException("Champ inconnu: " + field);
        }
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
