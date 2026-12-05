package it.rubrica.service;

import it.rubrica.model.Persona;
import it.rubrica.repository.PersonaRepository;
import java.util.*;

/**
 * GestoreContatti si occupa della logica di business relativa alla gestione dei contatti.
 */
public class GestoreContatti {
    private final List<Persona> contatti;
    private final PersonaRepository repository;

    /**
     * Crea un nuovo GestoreContatti con repository.
     * 
     * @param repository il repository da utilizzare per la persistenza
     */
    public GestoreContatti(PersonaRepository repository) {
        this.repository = repository;
        this.contatti = new ArrayList<>();
    }

    /**
     * Carica i contatti dal repository.
     * 
     * @throws Exception in caso di errore durante il caricamento
     */
    public void caricaContatti() throws Exception {
        List<Persona> caricati = repository.findAll();
        contatti.clear();
        contatti.addAll(caricati);
    }

    /**
     * Aggiunge una nuova persona al repository e alla lista in memoria.
     * 
     * @param p la persona da aggiungere
     * @throws Exception in caso di errore durante il salvataggio
     */
    public void aggiungiPersona(Persona p) throws Exception {
        repository.save(p);
        // Per semplicità e coerenza con l'ID generato dal DB, ricarichiamo tutto
        caricaContatti();
    }

    /**
     * Elimina una persona dalla lista e dal repository.
     * 
     * @param index l'indice della persona nella lista in memoria
     * @throws Exception in caso di errore durante l'eliminazione
     */
    public void eliminaPersona(int index) throws Exception {
        if (index >= 0 && index < contatti.size()) {
            Persona p = contatti.get(index);
            repository.delete(p);
            contatti.remove(index);
        }
    }

    /**
     * Modifica una persona esistente nel repository e nella lista in memoria.
     * 
     * @param index l'indice della persona da modificare
     * @param p la persona con i dati aggiornati
     * @throws Exception in caso di errore durante la modifica
     */
    public void modificaPersona(int index, Persona p) throws Exception {
        if (index >= 0 && index < contatti.size()) {
            repository.update(p);
            contatti.set(index, p);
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
     * Restituisce l'elenco completo dei contatti.
     * 
     * @return una lista contenente tutte le persone registrate
     */
    public List<Persona> getContatti() {
        return Collections.unmodifiableList(contatti);
    }
}
