package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.RoleEmploye;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IEmployeRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeServiceImplTest {

    @Mock
    private IEmployeRepository repository;

    private EmployeServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new EmployeServiceImpl(repository);
    }

    @Test
    @DisplayName("Valider une entité correcte")
    void check_validEntity_returnsTrue() {
        assertTrue(service.check(validEntity(null), true));
    }

    @ParameterizedTest
    @DisplayName("Refuser les champs obligatoires nuls, vides ou blancs")
    @CsvSource(value = {
            "nom,NULL",
            "nom,''",
            "nom,'  '",
            "prenom,NULL",
            "prenom,''",
            "prenom,'  '",
    }, nullValues = "NULL")
    void check_invalidRequiredField_returnsFalse(String field, String value) {
        Employe entity = validEntity(null);
        setInvalidField(entity, field, value);

        assertFalse(service.check(entity, true));
    }

    @Test
    @DisplayName("Créer une entité valide")
    void create_validEntity_savesEntity() {
        Employe entity = validEntity(null);
        when(repository.save(entity)).thenReturn(entity);

        Employe result = service.create(entity);

        assertSame(entity, result);
        verify(repository).save(entity);
    }

    @Test
    @DisplayName("Refuser une entité déjà identifiée lors de la création")
    void create_entityWithId_throwsIllegalArgumentException() {
        Employe entity = validEntity(1L);

        assertThrows(IllegalArgumentException.class, () -> service.create(entity));
        verify(repository, never()).save(any(Employe.class));
    }

    @Test
    @DisplayName("Refuser la création avec un champ obligatoire vide")
    void create_emptyRequiredField_throwsIllegalArgumentException() {
        Employe entity = validEntity(null);
        setInvalidField(entity, "nom", "");

        assertThrows(IllegalArgumentException.class, () -> service.create(entity));
        verify(repository, never()).save(any(Employe.class));
    }


    @Test
    @DisplayName("Refuser une entité nulle lors de la création")
    void create_nullEntity_throwsNullPointerException() {
        assertThrows(NullPointerException.class, () -> service.create(null));
        verify(repository, never()).save(any(Employe.class));
    }

    @Test
    @DisplayName("Trouver une entité existante")
    void findById_existingId_returnsEntity() {
        Long id = 1L;
        Employe entity = validEntity(id);
        when(repository.findById(id)).thenReturn(Optional.of(entity));

        Employe result = service.findById(id);

        assertSame(entity, result);
    }

    @Test
    @DisplayName("Lever une erreur pour une entité absente")
    void findById_unknownId_throwsResourceNotFoundException() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(99L));
    }

    @Test
    @DisplayName("Traiter zéro comme identifiant absent")
    void findById_zeroId_throwsResourceNotFoundException() {
        when(repository.findById(0L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(0L));
    }

    @Test
    @DisplayName("Lister les entités existantes")
    void findAll_entities_returnsList() {
        List<Employe> entities = List.of(validEntity(1L), validEntity(2L));
        when(repository.findAll()).thenReturn(entities);

        List<Employe> result = service.findAll();

        assertEquals(entities, result);
    }

    @Test
    @DisplayName("Retourner une liste vide sans entités")
    void findAll_emptyRepository_returnsEmptyList() {
        when(repository.findAll()).thenReturn(List.of());

        List<Employe> result = service.findAll();

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Propager une erreur du dépôt lors du listage")
    void findAll_repositoryFailure_throwsException() {
        when(repository.findAll()).thenThrow(new IllegalStateException("repository failure"));

        assertThrows(IllegalStateException.class, () -> service.findAll());
    }

    @Test
    @DisplayName("Modifier une entité existante")
    void update_existingId_copiesFieldsAndSaves() {
        Long id = 1L;
        Employe existing = validEntity(id);
        Employe source = validEntity(null);
        source.setNom("Nouveau");
        when(repository.findById(id)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        Employe result = service.update(id, source);

        assertSame(existing, result);
        assertEquals("Nouveau", existing.getNom());
        verify(repository).save(existing);
    }

    @Test
    @DisplayName("Refuser la modification d'une entité inconnue")
    void update_unknownId_throwsResourceNotFoundException() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> service.update(99L, validEntity(null)));
    }

    @Test
    @DisplayName("Refuser une modification avec un champ obligatoire vide")
    void update_emptyRequiredField_throwsIllegalArgumentException() {
        Long id = 1L;
        Employe existing = validEntity(id);
        Employe source = validEntity(null);
        setInvalidField(source, "nom", "");
        when(repository.findById(id)).thenReturn(Optional.of(existing));

        assertThrows(IllegalArgumentException.class, () -> service.update(id, source));
        verify(repository, never()).save(any(Employe.class));
    }

    @Test
    @DisplayName("Traiter zéro comme identifiant absent lors de la modification")
    void update_zeroId_throwsResourceNotFoundException() {
        when(repository.findById(0L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> service.update(0L, validEntity(null)));
    }

    @Test
    @DisplayName("Supprimer une entité existante")
    void deleteById_existingId_deletesEntity() {
        when(repository.existsById(1L)).thenReturn(true);

        service.deleteById(1L);

        verify(repository).deleteById(1L);
    }

    @Test
    @DisplayName("Refuser la suppression d'une entité inconnue")
    void deleteById_unknownId_throwsResourceNotFoundException() {
        when(repository.existsById(99L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> service.deleteById(99L));
        verify(repository, never()).deleteById(any());
    }

    @Test
    @DisplayName("Traiter zéro comme identifiant absent lors de la suppression")
    void deleteById_zeroId_throwsResourceNotFoundException() {
        when(repository.existsById(0L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> service.deleteById(0L));
    }


    private void setInvalidField(Employe entity, String field, String value) {
        switch (field) {
            case "nom" -> entity.setNom(value);
            case "prenom" -> entity.setPrenom(value);
            default -> throw new IllegalArgumentException("Champ inconnu: " + field);
        }
    }

    private Employe validEntity(Long id) {
        Employe entity = new Employe();
        entity.setIdEmploye(id);
        entity.setNom("Hiba");
        entity.setPrenom("Ben");
        entity.setRole(RoleEmploye.AGENT);
        return entity;
    }
}

