package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IPaiementRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PaiementServiceImplTest {

    @Mock
    private IPaiementRepository repository;

    private PaiementServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new PaiementServiceImpl(repository);
    }

    @ParameterizedTest
    @DisplayName("Trouver un paiement avec différents identifiants existants")
    @CsvSource({"1", "2", "3"})
    void findById_existingId_returnsPaiement(Long id) {
        Paiement paiement = paiement(id);
        when(repository.findById(id)).thenReturn(Optional.of(paiement));

        Paiement result = service.findById(id);

        assertSame(paiement, result);
    }

    @ParameterizedTest
    @DisplayName("Lever une erreur pour plusieurs identifiants absents")
    @CsvSource({"90", "99", "100"})
    void findById_unknownId_throwsResourceNotFoundException(Long id) {
        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(id));
    }

    @ParameterizedTest
    @DisplayName("Traiter zéro et les identifiants négatifs comme absents")
    @ValueSource(longs = {0L, -1L, -50L})
    void findById_zeroOrNegativeId_throwsResourceNotFoundException(Long id) {
        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(id));
    }

    @Test
    @DisplayName("Lever une erreur pour un identifiant nul")
    void findById_nullId_throwsNullPointerException() {
        when(repository.findById(null)).thenReturn(Optional.empty());

        assertThrows(NullPointerException.class, () -> service.findById(null));
    }

    @ParameterizedTest
    @DisplayName("Lister un ou plusieurs paiements")
    @ValueSource(ints = {1, 2, 3})
    void findAll_nonEmptyRepository_returnsAll(int size) {
        List<Paiement> paiements = new ArrayList<>();
        for (long id = 1; id <= size; id++) {
            paiements.add(paiement(id));
        }
        when(repository.findAll()).thenReturn(paiements);

        List<Paiement> result = service.findAll();

        assertEquals(size, result.size());
        assertSame(paiements, result);
    }

    @Test
    @DisplayName("Retourner une liste vide sans paiement")
    void findAll_emptyRepository_returnsEmptyList() {
        when(repository.findAll()).thenReturn(List.of());

        List<Paiement> result = service.findAll();

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Propager une erreur du dépôt lors du listage")
    void findAll_repositoryFailure_throwsException() {
        when(repository.findAll()).thenThrow(new IllegalStateException("repository failure"));

        assertThrows(IllegalStateException.class, () -> service.findAll());
    }

    private Paiement paiement(Long id) {
        Paiement paiement = new Paiement();
        paiement.setIdPaiement(id);
        return paiement;
    }
}
