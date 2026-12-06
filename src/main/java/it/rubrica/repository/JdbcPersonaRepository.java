package it.rubrica.repository;

import it.rubrica.model.Persona;
import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementazione di PersonaRepository che utilizza JDBC per la persistenza su un database MySQL.
 * Questa implementazione è "scoped" all'utente, ovvero opera solo sui dati di un utente specifico.
 */
public class JdbcPersonaRepository implements PersonaRepository {
    private final DataSource dataSource;
    private final Integer utenteId;

    /**
     * Crea un nuovo JdbcPersonaRepository.
     * 
     * @param dataSource la sorgente di dati per il database
     * @param utenteId l'ID dell'utente a cui appartengono i dati
     */
    public JdbcPersonaRepository(DataSource dataSource, Integer utenteId) {
        this.dataSource = dataSource;
        this.utenteId = utenteId;
    }

    @Override
    public List<Persona> findAll() throws Exception {
        List<Persona> personas = new ArrayList<>();
        String sql = "SELECT id, nome, cognome, indirizzo, telefono, eta FROM persone WHERE utente_id = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, utenteId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Integer eta = null;
                    int etaInt = rs.getInt("eta");
                    if (!rs.wasNull()) {
                        eta = etaInt;
                    }

                    Persona p = new Persona(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("cognome"),
                            rs.getString("indirizzo"),
                            rs.getString("telefono"),
                            eta
                    );
                    personas.add(p);
                }
            }
        }
        return personas;
    }

    @Override
    public void save(Persona persona) throws Exception {
        String sql = "INSERT INTO persone (utente_id, nome, cognome, indirizzo, telefono, eta) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, utenteId);
            pstmt.setString(2, persona.getNome());
            pstmt.setString(3, persona.getCognome());
            pstmt.setString(4, persona.getIndirizzo());
            pstmt.setString(5, persona.getTelefono());
            
            if (persona.getEta() != null) {
                pstmt.setInt(6, persona.getEta());
            } else {
                pstmt.setNull(6, Types.INTEGER);
            }
            
            pstmt.executeUpdate();

            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    persona.setId(generatedKeys.getInt(1));
                }
            }
        }
    }

    @Override
    public void update(Persona persona) throws Exception {
        String sql = "UPDATE persone SET nome = ?, cognome = ?, indirizzo = ?, telefono = ?, eta = ? WHERE id = ? AND utente_id = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, persona.getNome());
            pstmt.setString(2, persona.getCognome());
            pstmt.setString(3, persona.getIndirizzo());
            pstmt.setString(4, persona.getTelefono());
            
            if (persona.getEta() != null) {
                pstmt.setInt(5, persona.getEta());
            } else {
                pstmt.setNull(5, Types.INTEGER);
            }
            
            pstmt.setInt(6, persona.getId());
            pstmt.setInt(7, utenteId);
            
            pstmt.executeUpdate();
        }
    }

    @Override
    public void delete(Persona persona) throws Exception {
        String sql = "DELETE FROM persone WHERE id = ? AND utente_id = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, persona.getId());
            pstmt.setInt(2, utenteId);
            pstmt.executeUpdate();
        }
    }
}
