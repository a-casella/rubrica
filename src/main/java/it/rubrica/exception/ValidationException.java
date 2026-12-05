package it.rubrica.exception;

/**
 * Eccezione utilizzata per gestire errori di validazione
 * durante l'inserimento o la modifica dei dati di una persona.
 */
public class ValidationException extends Exception {
    /**
     * Crea una nuova ValidationException con il messaggio specificato.
     * 
     * @param message il messaggio di errore
     */
    public ValidationException(String message) {
        super(message);
    }
}
