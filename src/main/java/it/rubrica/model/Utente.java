package it.rubrica.model;

/**
 * Rappresenta un utente del sistema per l'autenticazione.
 */
public class Utente {
    private Integer id;
    private String username;
    private String password;

    /**
     * Crea una nuova istanza di Utente senza ID (per nuovi inserimenti).
     * 
     * @param username il nome utente
     * @param password la password dell'utente
     */
    public Utente(String username, String password) {
        this.username = username;
        this.password = password;
    }

    /**
     * Crea una nuova istanza di Utente con ID (per caricamento dal database).
     * 
     * @param id l'identificativo univoco
     * @param username il nome utente
     * @param password la password dell'utente
     */
    public Utente(Integer id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    // Getter e Setter
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getUsername() { return username; }

    public String getPassword() { return password; }

    @Override
    public String toString() {
        return String.format("Utente[id=%s, username=%s]", id, username);
    }
}
