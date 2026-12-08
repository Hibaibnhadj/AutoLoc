package tn.esprit.autoloc.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String ressource, String id) {
        super(ressource + " introuvable avec l'identifiant " + id);
    }

    // Step 1: works for any attribute and any value
    public ResourceNotFoundException(String ressource, String attribut, Object valeur) {
        super(ressource + " introuvable avec " + attribut + " = " + valeur);
    }
}
