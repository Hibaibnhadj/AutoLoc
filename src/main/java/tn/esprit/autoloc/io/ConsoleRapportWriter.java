package tn.esprit.autoloc.io;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ConsoleRapportWriter implements IRapportWriter {
    @Override
    public String ecrire(String entete, String total) {
        log.info(entete);
        return total;
    }
}