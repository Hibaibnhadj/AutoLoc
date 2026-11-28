package tn.esprit.autoloc.io;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TexteRapportWriterTest {
    @Test void ecrire_returnsHeaderAndTotal() {
        assertEquals("Agence: AutoLoc\nTotal: 50", new TexteRapportWriter().ecrire("Agence: AutoLoc", "Total: 50"));
    }
}
