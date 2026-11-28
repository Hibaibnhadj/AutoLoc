package tn.esprit.autoloc.io;

import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.ISimulationService;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class SimulationConsoleDecoratorTest {
    @Test void simuler_printsHeaderAndReturnsOnlyTotal() {
        ISimulationService delegate = mock(ISimulationService.class);
        RapportWriterFactory factory = mock(RapportWriterFactory.class);
        IRapportWriter writer = mock(IRapportWriter.class);
        Agence agence = new Agence();
        when(delegate.simuler(agence, 3, VehiculeOffre.STANDARD)).thenReturn("Id: 1, Nom: AutoLoc, Tel: 123\nTotal: 60");
        when(factory.creer("CONSOLE")).thenReturn(writer);
        when(writer.ecrire("Id: 1, Nom: AutoLoc, Tel: 123", "Total: 60")).thenReturn("Total: 60");
        SimulationConsoleDecorator decorator = new SimulationConsoleDecorator(delegate, factory);
        assertEquals("Total: 60", decorator.simuler(agence, 3, VehiculeOffre.STANDARD));
        verify(factory).creer("CONSOLE");
        verify(writer).ecrire("Id: 1, Nom: AutoLoc, Tel: 123", "Total: 60");
    }
}
