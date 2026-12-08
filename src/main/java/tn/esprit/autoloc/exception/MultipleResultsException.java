package tn.esprit.autoloc.exception;

// Step 2: raised when a search expected a single result but found several
public class MultipleResultsException extends RuntimeException {

    public MultipleResultsException(String ressource, String attribut, Object valeur, int nombre) {
        super(nombre + " " + ressource + "(s) trouvé(e)s avec " + attribut + " = " + valeur
                + " alors qu'un résultat unique était attendu");
    }
}
