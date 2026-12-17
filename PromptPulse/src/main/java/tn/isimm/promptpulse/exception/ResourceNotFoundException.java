package tn.isimm.promptpulse.exception;

/** Ressource absente de la base : traduite en HTTP 404. */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
