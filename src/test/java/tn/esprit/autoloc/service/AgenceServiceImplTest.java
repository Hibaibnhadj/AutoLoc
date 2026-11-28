package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.RoleEmploye;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AgenceServiceImplTest {

    @Mock
    private IAgenceRepository agenceRepository;

    @Mock
    private IVehiculeService vehiculeService;

    @Mock
    private IEmployeService employeService;

    private AgenceServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new AgenceServiceImpl(agenceRepository, vehiculeService, employeService);
    }

    @Test
    @DisplayName("Valider une agence correcte")
    void check_validAgence_returnsTrue() {
        assertTrue(service.check(validAgence(null), true));
    }

    @ParameterizedTest
    @DisplayName("Refuser les champs obligatoires nuls ou vides")
    @CsvSource(value = {
            "nom,NULL", "nom,''", "telephone,NULL", "telephone,''"
    }, nullValues = "NULL")
    void check_invalidRequiredField_returnsFalse(String field, String value) {
        Agence agence = validAgence(null);
        if (field.equals("nom")) {
            agence.setNom(value);
        } else {
            agence.setTelephone(value);
        }

        assertFalse(service.check(agence, true));
    }

    @Test
    @DisplayName("Créer une agence valide")
    void create_validAgence_savesAgence() {
        Agence agence = validAgence(null);
        when(agenceRepository.save(agence)).thenReturn(agence);

        Agence result = service.create(agence);

        assertSame(agence, result);
        verify(agenceRepository).save(agence);
    }

    @Test
    @DisplayName("Refuser une agence déjà identifiée")
    void create_existingId_throwsIllegalArgumentException() {
        Agence agence = validAgence(1L);

        assertThrows(IllegalArgumentException.class, () -> service.create(agence));
        verify(agenceRepository, never()).save(any(Agence.class));
    }

    @Test
    @DisplayName("Refuser une agence avec un nom blanc")
    void create_blankNom_throwsIllegalArgumentException() {
        Agence agence = validAgence(null);
        agence.setNom(" ");

        assertThrows(IllegalArgumentException.class, () -> service.create(agence));
    }

    @Test
    @DisplayName("Trouver une agence existante")
    void findById_existingId_returnsAgence() {
        Agence agence = validAgence(1L);
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));

        assertSame(agence, service.findById(1L));
    }

    @Test
    @DisplayName("Lever une erreur pour une agence absente")
    void findById_unknownId_throwsResourceNotFoundException() {
        when(agenceRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(99L));
    }

    @Test
    @DisplayName("Traiter zéro comme identifiant d'agence absent")
    void findById_zeroId_throwsResourceNotFoundException() {
        when(agenceRepository.findById(0L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(0L));
    }

    @Test
    @DisplayName("Lister les agences")
    void findAll_agences_returnsList() {
        List<Agence> agences = List.of(validAgence(1L));
        when(agenceRepository.findAll()).thenReturn(agences);

        assertEquals(agences, service.findAll());
    }

    @Test
    @DisplayName("Retourner une liste vide sans agence")
    void findAll_emptyRepository_returnsEmptyList() {
        when(agenceRepository.findAll()).thenReturn(List.of());

        assertTrue(service.findAll().isEmpty());
    }

    @Test
    @DisplayName("Modifier une agence existante")
    void update_existingId_copiesFieldsAndSaves() {
        Agence existing = validAgence(1L);
        Agence source = validAgence(null);
        source.setNom("Agence nouvelle");
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(agenceRepository.save(existing)).thenReturn(existing);

        Agence result = service.update(1L, source);

        assertSame(existing, result);
        assertEquals("Agence nouvelle", existing.getNom());
        verify(agenceRepository).save(existing);
    }

    @Test
    @DisplayName("Refuser la modification d'une agence inconnue")
    void update_unknownId_throwsResourceNotFoundException() {
        when(agenceRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.update(99L, validAgence(null)));
    }

    @Test
    @DisplayName("Refuser une modification avec téléphone vide")
    void update_emptyTelephone_throwsIllegalArgumentException() {
        Agence source = validAgence(null);
        source.setTelephone("");
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(validAgence(1L)));

        assertThrows(IllegalArgumentException.class, () -> service.update(1L, source));
    }

    @Test
    @DisplayName("Supprimer une agence existante")
    void deleteById_existingId_deletesAgence() {
        when(agenceRepository.existsById(1L)).thenReturn(true);

        service.deleteById(1L);

        verify(agenceRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Refuser la suppression d'une agence absente")
    void deleteById_unknownId_throwsResourceNotFoundException() {
        when(agenceRepository.existsById(99L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> service.deleteById(99L));
    }

    @Test
    @DisplayName("Vérifier la présence de véhicules")
    void hasVehicules_withVehicules_returnsTrue() {
        Agence agence = validAgence(1L);
        agence.setVehicules(Set.of(new Vehicule()));
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));

        assertTrue(service.hasVehicules(1L));
    }

    @Test
    @DisplayName("Retourner faux sans véhicule")
    void hasVehicules_withoutVehicules_returnsFalse() {
        Agence agence = validAgence(1L);
        agence.setVehicules(new HashSet<>());
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));

        assertFalse(service.hasVehicules(1L));
    }

    @Test
    @DisplayName("Lever une erreur si l'agence de recherche est absente")
    void hasVehicules_unknownId_throwsResourceNotFoundException() {
        when(agenceRepository.findById(0L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.hasVehicules(0L));
    }

    @Test
    @DisplayName("Ajouter les employés et mettre à jour l'effectif")
    void updateWithEmployes_newEmployee_savesEmployeeAndEffectif() {
        Agence existing = validAgence(1L);
        Agence source = validAgence(null);
        Employe employe = validEmploye(null);
        source.setEmployes(new HashSet<>(Set.of(employe)));
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(agenceRepository.save(existing)).thenReturn(existing);
        when(employeService.create(employe)).thenReturn(employe);

        Agence result = service.updateWithEmployes(1L, source);

        assertEquals(1, result.getEffectif());
        assertSame(existing, employe.getAgence());
        verify(employeService).create(employe);
        verify(agenceRepository, times(2)).save(existing);
    }

    @Test
    @DisplayName("Mettre l'effectif à zéro sans nouveaux employés")
    void updateWithEmployes_emptyEmployeeSet_setsEffectifToZero() {
        Agence existing = validAgence(1L);
        Agence source = validAgence(null);
        source.setEmployes(new HashSet<>());
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(agenceRepository.save(existing)).thenReturn(existing);

        Agence result = service.updateWithEmployes(1L, source);

        assertEquals(0, result.getEffectif());
        verify(employeService, never()).create(any(Employe.class));
    }

    @Test
    @DisplayName("Calculer le rapport de simulation")
    void simuler_withVehicule_returnsHeaderAndTotal() {
        Agence agence = validAgence(1L);
        Vehicule vehicule = validVehicule();
        agence.setVehicules(Set.of(vehicule));
        when(vehiculeService.calculTarif(vehicule, 2, VehiculeOffre.STANDARD)).thenReturn(200.0);

        String result = service.simuler(agence, 2, VehiculeOffre.STANDARD);

        assertTrue(result.contains("Id: 1, Nom: Agence test, Tel: 12345678"));
        assertTrue(result.endsWith("Total: 200.0"));
    }

    @Test
    @DisplayName("Retourner zéro pour une agence sans véhicule")
    void simuler_emptyVehicules_returnsZeroTotal() {
        Agence agence = validAgence(1L);
        agence.setVehicules(new HashSet<>());

        String result = service.simuler(agence, 0, VehiculeOffre.STANDARD);

        assertTrue(result.endsWith("Total: 0.0"));
    }

    private Agence validAgence(Long id) {
        Agence agence = new Agence();
        agence.setIdAgence(id);
        agence.setNom("Agence test");
        agence.setVille("Tunis");
        agence.setAdresse("1 Rue test");
        agence.setTelephone("12345678");
        agence.setVehicules(new HashSet<>());
        return agence;
    }

    private Employe validEmploye(Long id) {
        Employe employe = new Employe();
        employe.setIdEmploye(id);
        employe.setNom("Ali");
        employe.setPrenom("Ben");
        employe.setRole(RoleEmploye.AGENT);
        return employe;
    }

    private Vehicule validVehicule() {
        Vehicule vehicule = new Vehicule();
        vehicule.setTarifJournalier(new BigDecimal("100.00"));
        return vehicule;
    }
}
