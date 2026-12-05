package it.rubrica.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PersonaTest {

    @Test
    void testPersonaCreationAndGetters() {
        Persona p = new Persona("Mario", "Rossi", "Via Roma 1", "123456", 30);
        assertEquals("Mario", p.getNome());
        assertEquals("Rossi", p.getCognome());
        assertEquals("Via Roma 1", p.getIndirizzo());
        assertEquals("123456", p.getTelefono());
        assertEquals(30, p.getEta());
    }

    @Test
    void testSetters() {
        Persona p = new Persona("Mario", "Rossi", "Via Roma 1", "123456", 30);
        p.setNome("Luigi");
        p.setCognome("Verdi");
        p.setIndirizzo("Via Milano 2");
        p.setTelefono("654321");
        p.setEta(35);

        assertEquals("Luigi", p.getNome());
        assertEquals("Verdi", p.getCognome());
        assertEquals("Via Milano 2", p.getIndirizzo());
        assertEquals("654321", p.getTelefono());
        assertEquals(35, p.getEta());
    }

    @Test
    void testToFileString() {
        Persona p = new Persona("Steve", "Jobs", "via Cupertino 13", "0612344", 56);
        assertEquals("Steve;Jobs;via Cupertino 13;0612344;56", p.toFileString());
    }

    @Test
    void testToString() {
        Persona p = new Persona("Steve", "Jobs", "via Cupertino 13", "0612344", 56);
        assertTrue(p.toString().contains("Steve"));
        assertTrue(p.toString().contains("Jobs"));
        assertTrue(p.toString().contains("0612344"));
    }
}
