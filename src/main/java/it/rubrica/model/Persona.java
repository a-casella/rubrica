package it.rubrica.model;

/**
 * Rappresenta una persona all'interno della rubrica.
 * Contiene le informazioni anagrafiche di base.
 */
public class Persona {
    private Integer id;
    private String nome;
    private String cognome;
    private String indirizzo;
    private String telefono;
    private Integer eta;

    /**
     * Crea una nuova istanza di Persona senza ID (per nuovi inserimenti).
     * 
     * @param nome nome della persona
     * @param cognome il cognome della persona
     * @param indirizzo l'indirizzo della persona
     * @param telefono il numero di telefono della persona
     * @param eta l'età della persona
     */
    public Persona(String nome, String cognome, String indirizzo, String telefono, Integer eta) {
        this.nome = nome;
        this.cognome = cognome;
        this.indirizzo = indirizzo;
        this.telefono = telefono;
        this.eta = eta;
    }

    /**
     * Crea una nuova istanza di Persona con ID (per caricamento dal database).
     * 
     * @param id l'identificativo univoco
     * @param nome nome della persona
     * @param cognome il cognome della persona
     * @param indirizzo l'indirizzo della persona
     * @param telefono il numero di telefono della persona
     * @param eta l'età della persona
     */
    public Persona(Integer id, String nome, String cognome, String indirizzo, String telefono, Integer eta) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.indirizzo = indirizzo;
        this.telefono = telefono;
        this.eta = eta;
    }

    // Getter e Setter
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCognome() { return cognome; }
    public void setCognome(String cognome) { this.cognome = cognome; }

    public String getIndirizzo() { return indirizzo; }
    public void setIndirizzo(String indirizzo) { this.indirizzo = indirizzo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public Integer getEta() { return eta; }
    public void setEta(Integer eta) { this.eta = eta; }

    /**
     * Converte l'oggetto Persona in una stringa formattata per la persistenza su file.
     * 
     * @return una stringa che rappresenta i dati della persona
     */
    public String toFileString() {
        return String.format("%s;%s;%s;%s;%s", nome, cognome, indirizzo, telefono, eta);
    }

    @Override
    public String toString() {
        return String.format("Persona[id=%s, nome=%s, cognome=%s, indirizzo=%s, telefono=%s, eta=%s]", 
            id, nome, cognome, indirizzo, telefono, eta);
    }
}
