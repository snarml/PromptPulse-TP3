package tn.isimm.promptpulse.exception;

/** Ollama ou le serveur MCP est injoignable : traduite en HTTP 503. */
public class AssistantUnavailableException extends RuntimeException {

    public AssistantUnavailableException(Throwable cause) {
        super("Assistant indisponible : vérifiez qu'Ollama et le serveur MCP (port 8081) sont démarrés.", cause);
    }
}
