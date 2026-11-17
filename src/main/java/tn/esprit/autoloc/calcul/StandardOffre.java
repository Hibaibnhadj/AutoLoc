package tn.esprit.autoloc.calcul;

import org.springframework.stereotype.Component;

@Component("standard")
public class StandardOffre implements IOffreStrategy {
    @Override
    public double calculer(double tarifJour, int jours) {
        return tarifJour * jours;
    }
}
