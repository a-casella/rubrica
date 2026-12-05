package it.rubrica.model;

/**
 * Rappresenta una persona all'interno della rubrica.
 * Contiene le informazioni anagrafiche di base.
 */
public class Persona {
    private String nome;
    private String cognome;
    private String indirizzo;
    private String telefono;
    private int eta;

    /**
     * Crea una nuova istanza di Persona.
     * 
     * @param nome nome della persona
     * @param cognome il cognome della persona
     * @param indirizzo l'indirizzo della persona
     * @param telefono il numero di telefono della persona
     * @param eta l'età della persona
     */
    public Persona(String nome, String cognome, String indirizzo, String telefono, int eta) {
        this.nome = nome;
        this.cognome = cognome;
        this.indirizzo = indirizzo;
        this.telefono = telefono;
        this.eta = eta;
    }

    // Getter e Setter
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCognome() { return cognome; }
    public void setCognome(String cognome) { this.cognome = cognome; }

    public String getIndirizzo() { return indirizzo; }
    public void setIndirizzo(String indirizzo) { this.indirizzo = indirizzo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public int getEta() { return eta; }
    public void setEta(int eta) { this.eta = eta; }

    /**
     * Converte l'oggetto Persona in una stringa formattata per la persistenza su file.
     * Il formato utilizzato è delimitato dal punto e virgola (;).
     * 
     * @return una stringa che rappresenta i dati della persona
     */
    public String toFileString() {
        return String.format("%s;%s;%s;%s;%d", nome, cognome, indirizzo, telefono, eta);
    }

    @Override
    public String toString() {
        return String.format("Persona[nome=%s, cognome=%s, indirizzo=%s, telefono=%s, eta=%d]", 
            nome, cognome, indirizzo, telefono, eta);
    }
}
