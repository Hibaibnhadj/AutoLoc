package tn.esprit.autoloc;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UtilsTest {

    @Test
    @DisplayName("Considérer une chaîne renseignée comme non vide")
    void isNotEmpty_nonEmptyString_returnsTrue() {
        assertTrue(Utils.isNotEmpty("AutoLoc"));
    }

    @Test
    @DisplayName("Considérer null comme vide")
    void isNotEmpty_null_returnsFalse() {
        assertFalse(Utils.isNotEmpty(null));
    }

    @Test
    @DisplayName("Considérer les espaces comme vides")
    void isNotEmpty_spaces_returnsFalse() {
        assertFalse(Utils.isNotEmpty("   "));
    }

    @ParameterizedTest
    @DisplayName("Considérer les chaînes vides ou blanches comme vides")
    @ValueSource(strings = {"", " ", "   ", "\t"})
    void isNotEmpty_emptyOrWhitespace_returnsFalse(String value) {
        assertFalse(Utils.isNotEmpty(value));
    }
}
