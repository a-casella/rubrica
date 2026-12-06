package it.rubrica.service;

import it.rubrica.model.Utente;
import it.rubrica.repository.UtenteRepository;
import java.util.Optional;

/**
 * Servizio per la gestione della logica di business relativa all'utente.
 */
public class GestoreUtente {
    private final UtenteRepository utenteRepository;

    /**
     * Crea un nuovo GestoreUtente.
     * 
     * @param utenteRepository il repository per la persistenza degli utenti
     */
    public GestoreUtente(UtenteRepository utenteRepository) {
        this.utenteRepository = utenteRepository;
    }

    /**
     * Verifica le credenziali fornite per l'accesso.
     * 
     * @param username il nome utente inserito
     * @param password la password inserita
     * @return un Optional contenente l'utente se le credenziali sono valide, altrimenti vuoto
     * @throws Exception in caso di errore durante la ricerca nel database
     */
    public Optional<Utente> autentica(String username, String password) throws Exception {
        Optional<Utente> utenteOpz = utenteRepository.findByUsername(username);

        if (utenteOpz.isPresent()) {
            Utente utente = utenteOpz.get();
            // Per semplicità confrontiamo le password in chiaro
            if (utente.getPassword().equals(password)) {
                return Optional.of(utente);
            }
        }

        return Optional.empty();
    }
}
