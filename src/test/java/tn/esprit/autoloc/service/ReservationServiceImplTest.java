package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IReservationRepository;
import java.time.LocalDate;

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
class ReservationServiceImplTest {

    @Mock
    private IReservationRepository repository;

    private ReservationServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new ReservationServiceImpl(repository);
    }

    @Test
    @DisplayName("Valider une entité correcte")
    void check_validEntity_returnsTrue() {
        assertTrue(service.check(validEntity(null), true));
    }

    @Test
    @DisplayName("Retourner vrai pour un véhicule nul sans validation spécifique")
    void check_nullEntity_returnsTrue() {
        assertTrue(service.check(null, true));
    }

    @Test
    @DisplayName("Créer une entité valide")
    void create_validEntity_savesEntity() {
        Reservation entity = validEntity(null);
        when(repository.save(entity)).thenReturn(entity);

        Reservation result = service.create(entity);

        assertSame(entity, result);
        verify(repository).save(entity);
    }

    @Test
    @DisplayName("Refuser une entité déjà identifiée lors de la création")
    void create_entityWithId_throwsIllegalArgumentException() {
        Reservation entity = validEntity(1L);

        assertThrows(IllegalArgumentException.class, () -> service.create(entity));
        verify(repository, never()).save(any(Reservation.class));
    }

    @Test
    @DisplayName("Créer un contrat avec un champ optionnel nul")
    void create_nullDateSignature_savesContrat() {
        Reservation entity = validEntity(null);
        entity.setDateDebut(null);
        when(repository.save(entity)).thenReturn(entity);

        Reservation result = service.create(entity);

        assertSame(entity, result);
        verify(repository).save(entity);
    }


    @Test
    @DisplayName("Refuser une entité nulle lors de la création")
    void create_nullEntity_throwsNullPointerException() {
        assertThrows(NullPointerException.class, () -> service.create(null));
        verify(repository, never()).save(any(Reservation.class));
    }

    @Test
    @DisplayName("Trouver une entité existante")
    void findById_existingId_returnsEntity() {
        Long id = 1L;
        Reservation entity = validEntity(id);
        when(repository.findById(id)).thenReturn(Optional.of(entity));

        Reservation result = service.findById(id);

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
        List<Reservation> entities = List.of(validEntity(1L), validEntity(2L));
        when(repository.findAll()).thenReturn(entities);

        List<Reservation> result = service.findAll();

        assertEquals(entities, result);
    }

    @Test
    @DisplayName("Retourner une liste vide sans entités")
    void findAll_emptyRepository_returnsEmptyList() {
        when(repository.findAll()).thenReturn(List.of());

        List<Reservation> result = service.findAll();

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
        Reservation existing = validEntity(id);
        Reservation source = validEntity(null);
        source.setDateDebut(LocalDate.of(2026, 2, 2));
        when(repository.findById(id)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        Reservation result = service.update(id, source);

        assertSame(existing, result);
        assertEquals(LocalDate.of(2026, 2, 2), existing.getDateDebut());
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
    @DisplayName("Refuser une modification avec une source nulle")
    void update_nullSource_throwsNullPointerException() {
        when(repository.findById(1L)).thenReturn(Optional.of(validEntity(1L)));

        assertThrows(NullPointerException.class, () -> service.update(1L, null));
        verify(repository, never()).save(any(Reservation.class));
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


    private Reservation validEntity(Long id) {
        Reservation entity = new Reservation();
        entity.setIdReservation(id);
        entity.setDateDebut(LocalDate.of(2025, 1, 1));
        entity.setDateFin(LocalDate.of(2025, 1, 2));
        entity.setStatut(StatutReservation.EN_ATTENTE);
        return entity;
    }
}

