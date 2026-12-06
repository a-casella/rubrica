package it.rubrica.service;

import it.rubrica.model.Utente;
import it.rubrica.repository.UtenteRepository;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class GestoreUtenteTest {

    /**
     * Implementazione "Fake" del repository per i test unitari.
     */
    private static class FakeUtenteRepository implements UtenteRepository {
        private final List<Utente> data;

        public FakeUtenteRepository(List<Utente> initialData) {
            this.data = new ArrayList<>(initialData);
        }

        @Override
        public Optional<Utente> findByUsername(String username) throws Exception {
            return data.stream()
                    .filter(u -> u.getUsername().equals(username))
                    .findFirst();
        }
    }

    @Test
    void testAutenticazioneSuccesso() throws Exception {
        Utente utente = new Utente("admin", "password123");
        utente.setId(1);
        
        // Inizializziamo il repository direttamente con l'utente necessario per il test
        FakeUtenteRepository repository = new FakeUtenteRepository(List.of(utente));
        GestoreUtente gestoreUtente = new GestoreUtente(repository);

        Optional<Utente> risultato = gestoreUtente.autentica("admin", "password123");
        
        assertTrue(risultato.isPresent());
        assertEquals("admin", risultato.get().getUsername());
    }

    @Test
    void testAutenticazionePasswordErrata() throws Exception {
        Utente utente = new Utente("admin", "password123");
        utente.setId(1);
        
        FakeUtenteRepository repository = new FakeUtenteRepository(List.of(utente));
        GestoreUtente gestoreUtente = new GestoreUtente(repository);

        Optional<Utente> risultato = gestoreUtente.autentica("admin", "password_sbagliata");
        
        assertFalse(risultato.isPresent());
    }

    @Test
    void testAutenticazioneUtenteInesistente() throws Exception {
        // Repository vuoto
        FakeUtenteRepository repository = new FakeUtenteRepository(List.of());
        GestoreUtente gestoreUtente = new GestoreUtente(repository);

        Optional<Utente> risultato = gestoreUtente.autentica("non_esisto", "qualcosa");
        
        assertFalse(risultato.isPresent());
    }
}
