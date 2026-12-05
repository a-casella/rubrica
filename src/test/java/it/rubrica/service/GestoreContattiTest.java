package it.rubrica.service;

import it.rubrica.model.Persona;
import it.rubrica.repository.PersonaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GestoreContattiTest {

    private GestoreContatti gestore;
    private FakePersonaRepository repository;

    /**
     * Implementazione "Fake" del repository per i test unitari.
     */
    private static class FakePersonaRepository implements PersonaRepository {
        private final List<Persona> data = new ArrayList<>();

        @Override
        public List<Persona> findAll() {
            return new ArrayList<>(data);
        }

        @Override
        public void save(Persona persona) {
            data.add(persona);
        }

        @Override
        public void update(Persona persona) {
            for (int i = 0; i < data.size(); i++) {
                if (data.get(i).getId() != null && data.get(i).getId().equals(persona.getId())) {
                    data.set(i, persona);
                    return;
                }
            }
        }

        @Override
        public void delete(Persona persona) {
            data.removeIf(p -> p.getId() != null && p.getId().equals(persona.getId()));
        }
    }

    @BeforeEach
    void setUp() {
        repository = new FakePersonaRepository();
        gestore = new GestoreContatti(repository);
    }

    @Test
    void testAggiuntaPersona() throws Exception {
        Persona p = new Persona("Mario", "Rossi", "Via Roma 1", "123456", 30);
        gestore.aggiungiPersona(p);
        
        assertEquals(1, gestore.getContatti().size());
        assertEquals("Mario", gestore.getContatti().getFirst().getNome());
    }

    @Test
    void testEliminaPersona() throws Exception {
        Persona p1 = new Persona("Mario", "Rossi", "Via Roma 1", "123456", 30);
        p1.setId(1);
        Persona p2 = new Persona("Luigi", "Verdi", "Via Milano 2", "654321", 25);
        p2.setId(2);
        
        gestore.aggiungiPersona(p1);
        gestore.aggiungiPersona(p2);
        
        gestore.eliminaPersona(0);
        assertEquals(1, gestore.getContatti().size());
        assertEquals("Luigi", gestore.getContatti().getFirst().getNome());
    }

    @Test
    void testModificaPersona() throws Exception {
        Persona p = new Persona("Mario", "Rossi", "Via Roma 1", "123456", 30);
        p.setId(1);
        gestore.aggiungiPersona(p);
        
        Persona pModificato = new Persona("Mario", "Verdi", "Via Milano 2", "654321", 35);
        pModificato.setId(1);
        gestore.modificaPersona(0, pModificato);
        
        assertEquals("Verdi", gestore.getContatti().getFirst().getCognome());
        assertEquals(35, gestore.getContatti().getFirst().getEta());
    }

    @Test
    void testCaricamentoDati() throws Exception {
        Persona p = new Persona("Steve", "Jobs", "via Cupertino 13", "0612344", 56);
        p.setId(1);
        repository.save(p);
        
        gestore.caricaContatti();
        
        assertEquals(1, gestore.getContatti().size());
        assertEquals("Steve", gestore.getContatti().getFirst().getNome());
    }
}
