package tn.esprit.autoloc.io;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class RapportWriterFactoryTest {
    private final RapportWriterFactory factory = new RapportWriterFactory();
    @Test void creer_console_returnsConsoleWriter() { assertInstanceOf(ConsoleRapportWriter.class, factory.creer("CONSOLE")); }
    @Test void creer_otherType_returnsTextWriter() { assertInstanceOf(TexteRapportWriter.class, factory.creer("TEXTE")); }
    @Test void creer_null_returnsTextWriter() { assertInstanceOf(TexteRapportWriter.class, factory.creer(null)); }
}
