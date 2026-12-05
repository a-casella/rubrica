package it.rubrica.service;

import it.rubrica.model.Persona;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Vector;

import static org.junit.jupiter.api.Assertions.*;

class GestoreContattiTest {

    private GestoreContatti gestore;

    @TempDir
    Path tempDir;

    @BeforeEach
    void setUp() {
        gestore = new GestoreContatti();
    }

    @Test
    void testAggiuntaPersona() {
        Persona p = new Persona("Mario", "Rossi", "Via Roma 1", "123456", 30);
        gestore.aggiungiPersona(p);
        assertEquals(1, gestore.getContatti().size());
        assertEquals("Mario", gestore.getContatti().get(0).getNome());
    }

    @Test
    void testEliminaPersona() {
        Persona p1 = new Persona("Mario", "Rossi", "Via Roma 1", "123456", 30);
        Persona p2 = new Persona("Luigi", "Verdi", "Via Milano 2", "654321", 25);
        gestore.aggiungiPersona(p1);
        gestore.aggiungiPersona(p2);
        
        gestore.eliminaPersona(0);
        assertEquals(1, gestore.getContatti().size());
        assertEquals("Luigi", gestore.getContatti().get(0).getNome());
    }

    @Test
    void testModificaPersona() {
        Persona p = new Persona("Mario", "Rossi", "Via Roma 1", "123456", 30);
        gestore.aggiungiPersona(p);
        
        Persona pModificato = new Persona("Mario", "Verdi", "Via Milano 2", "654321", 35);
        gestore.modificaPersona(0, pModificato);
        
        assertEquals("Verdi", gestore.getContatti().get(0).getCognome());
        assertEquals(35, gestore.getContatti().get(0).getEta());
    }

    @Test
    void testSalvataggioECaricamento() throws IOException {
        String testFile = tempDir.resolve("test_contatti.txt").toString();
        
        Persona p1 = new Persona("Steve", "Jobs", "via Cupertino 13", "0612344", 56);
        Persona p2 = new Persona("Bill", "Gates", "via Redmond 10", "06688989", 60);
        gestore.aggiungiPersona(p1);
        gestore.aggiungiPersona(p2);
        
        gestore.salvaSuFile(testFile);
        
        GestoreContatti nuovoGestore = new GestoreContatti();
        nuovoGestore.caricaDaFile(testFile);
        
        assertEquals(2, nuovoGestore.getContatti().size());
        assertEquals("Steve", nuovoGestore.getContatti().get(0).getNome());
        assertEquals("Jobs", nuovoGestore.getContatti().get(0).getCognome());
        assertEquals("Bill", nuovoGestore.getContatti().get(1).getNome());
        assertEquals("Gates", nuovoGestore.getContatti().get(1).getCognome());
    }
}
