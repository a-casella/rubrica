package it.rubrica.service;

import it.rubrica.model.Persona;
import java.io.*;
import java.util.*;

/**
 * GestoreContatti si occupa della logica di business relativa alla gestione dei contatti.
 * Gestisce l'elenco dei contatti e la loro persistenza su file.
 */
public class GestoreContatti {
    private final Vector<Persona> contatti;

    /**
     * Crea un nuovo GestoreContatti con un elenco di contatti vuoto.
     */
    public GestoreContatti() {
        this.contatti = new Vector<>();
    }

    /**
     * Carica i contatti da un file specificato.
     * 
     * @param filePath il percorso del file da cui caricare i dati
     */
    public void caricaDaFile(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            return;
        }

        try (Scanner scanner = new Scanner(file)) {
            contatti.clear();
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                // Salta le righe vuote per evitare errori di parsing
                if (line.trim().isEmpty()) {
                    continue;
                }
                // Suddivide la riga in base al separatore ';'
                String[] parts = line.split(";");
                if (parts.length == 5) {
                    try {
                        String nome = parts[0];
                        String cognome = parts[1];
                        String indirizzo = parts[2];
                        String telefono = parts[3];
                        int eta = Integer.parseInt(parts[4]);
                        contatti.add(new Persona(nome, cognome, indirizzo, telefono, eta));
                    } catch (NumberFormatException e) {
                        System.err.println("Errore nel parsing dell'età: " + e.getMessage());
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("File non trovato: " + e.getMessage());
        }
    }

    /**
     * Salva l'elenco corrente dei contatti su un file.
     * 
     * @param filePath il percorso del file dove salvare i dati
     */
    public void salvaSuFile(String filePath) {
        try (PrintStream ps = new PrintStream(filePath)) {
            contatti.forEach(p -> ps.println(p.toFileString()));
        } catch (FileNotFoundException e) {
            System.err.println("Errore nel salvataggio: " + e.getMessage());
        }
    }

    /**
     * Aggiunge una nuova persona all'elenco dei contatti.
     * 
     * @param p la persona da aggiungere
     */
    public void aggiungiPersona(Persona p) {
        contatti.add(p);
    }

    /**
     * Elimina una persona dall'elenco in base al suo indice.
     * 
     * @param index l'indice della persona da eliminare
     */
    public void eliminaPersona(int index) {
        if (index >= 0 && index < contatti.size()) {
            contatti.remove(index);
        }
    }

    /**
     * Recupera una persona dall'elenco in base al suo indice.
     * 
     * @param index l'indice della persona da recuperare
     * @return la persona trovata, oppure null se l'indice non è valido
     */
    public Persona getPersona(int index) {
        if (index >= 0 && index < contatti.size()) {
            return contatti.get(index);
        }
        return null;
    }

    /**
     * Modifica una persona esistente nell'elenco.
     * 
     * @param index l'indice della persona da modificare
     * @param p l'istanza della persona con i dati aggiornati
     */
    public void modificaPersona(int index, Persona p) {
        if (index >= 0 && index < contatti.size()) {
            contatti.set(index, p);
        }
    }

    /**
     * Restituisce l'elenco completo dei contatti.
     * 
     * @return un Vector contenente tutte le persone registrate
     */
    public Vector<Persona> getContatti() {
        return contatti;
    }
}
