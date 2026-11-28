package tn.esprit.autoloc.io;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ConsoleRapportWriterTest {
    @Test void ecrire_logsHeaderAndReturnsTotal() {
        assertEquals("Total: 50", new ConsoleRapportWriter().ecrire("Agence: AutoLoc", "Total: 50"));
    }
}
