package it.rubrica.repository;

import it.rubrica.model.Utente;
import java.util.Optional;

/**
 * Interfaccia che definisce le operazioni sul repository degli utenti.
 */
public interface UtenteRepository {
    /**
     * Trova un utente per il suo nome utente.
     * 
     * @param username il nome utente da cercare
     * @return un Optional contenente l'utente se trovato, altrimenti vuoto
     * @throws Exception in caso di errore
     */
    Optional<Utente> findByUsername(String username) throws Exception;
}
