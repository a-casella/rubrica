package it.rubrica.repository;

import it.rubrica.model.Persona;
import java.util.List;

/**
 * Interfaccia che definisce le operazioni CRUD su una collezione di persone.
 * Seguendo il pattern Repository, si occupa esclusivamente della persistenza.
 */
public interface PersonaRepository {
    /**
     * Recupera tutti i dati dalla sorgente di persistenza.
     * 
     * @return una lista di oggetti Persona
     * @throws Exception in caso di errore
     */
    List<Persona> findAll() throws Exception;

    /**
     * Salva una nuova persona nella sorgente di persistenza.
     * 
     * @param persona la persona da salvare
     * @throws Exception in caso di errore
     */
    void save(Persona persona) throws Exception;

    /**
     * Aggiorna i dati di una persona esistente.
     * 
     * @param persona la persona con i dati aggiornati
     * @throws Exception in caso di errore
     */
    void update(Persona persona) throws Exception;

    /**
     * Elimina una persona dalla sorgente di persistenza.
     * 
     * @param persona la persona da eliminare
     * @throws Exception in caso di errore
     */
    void delete(Persona persona) throws Exception;
}
