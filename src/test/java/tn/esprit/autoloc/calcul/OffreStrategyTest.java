package tn.esprit.autoloc.calcul;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OffreStrategyTest {

    @Test
    @DisplayName("Calculer le tarif standard")
    void standard_calculerPositiveValues_returnsProduct() {
        assertEquals(300.0, new StandardOffre().calculer(100.0, 3), 0.0001);
    }

    @Test
    @DisplayName("Retourner zéro pour une durée standard nulle")
    void standard_calculerZeroDays_returnsZero() {
        assertEquals(0.0, new StandardOffre().calculer(100.0, 0), 0.0001);
    }

    @Test
    @DisplayName("Calculer une durée standard négative")
    void standard_calculerNegativeDays_returnsNegativeTotal() {
        assertEquals(-200.0, new StandardOffre().calculer(100.0, -2), 0.0001);
    }

    @Test
    @DisplayName("Calculer le tarif weekend avec remise")
    void weekend_calculerPositiveValues_returnsDiscountedTotal() {
        assertEquals(240.0, new WeekendOffre().calculer(100.0, 3), 0.0001);
    }

    @Test
    @DisplayName("Retourner zéro pour une durée weekend nulle")
    void weekend_calculerZeroDays_returnsZero() {
        assertEquals(0.0, new WeekendOffre().calculer(100.0, 0), 0.0001);
    }

    @Test
    @DisplayName("Calculer une durée weekend négative")
    void weekend_calculerNegativeDays_returnsNegativeTotal() {
        assertEquals(-160.0, new WeekendOffre().calculer(100.0, -2), 0.0001);
    }

    @Test
    @DisplayName("Calculer une longue durée sans remise supplémentaire")
    void longueDuree_belowThreshold_returnsDiscountedTotal() {
        assertEquals(1500.0, new LongueDureeOffre().calculer(500.0, 4), 0.0001);
    }

    @Test
    @DisplayName("Appliquer la remise supplémentaire au-dessus du seuil")
    void longueDuree_aboveThreshold_returnsAdditionalDiscount() {
        assertEquals(2137.5, new LongueDureeOffre().calculer(1000.0, 3), 0.0001);
    }

    @Test
    @DisplayName("Retourner zéro pour une longue durée nulle")
    void longueDuree_zeroDays_returnsZero() {
        assertEquals(0.0, new LongueDureeOffre().calculer(100.0, 0), 0.0001);
    }
}
