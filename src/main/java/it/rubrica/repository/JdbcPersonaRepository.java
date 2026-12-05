package it.rubrica.repository;

import it.rubrica.model.Persona;
import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementazione di PersonaRepository che utilizza JDBC per la persistenza su un database MySQL.
 */
public class JdbcPersonaRepository implements PersonaRepository {
    private final DataSource dataSource;

    /**
     * Crea un nuovo JdbcPersonaRepository.
     * 
     * @param dataSource la sorgente di dati per il database
     */
    public JdbcPersonaRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public List<Persona> findAll() throws Exception {
        List<Persona> personas = new ArrayList<>();
        String sql = "SELECT id, nome, cognome, indirizzo, telefono, eta FROM persone";

        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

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
        return personas;
    }

    @Override
    public void save(Persona persona) throws Exception {
        String sql = "INSERT INTO persone (nome, cognome, indirizzo, telefono, eta) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, persona.getNome());
            pstmt.setString(2, persona.getCognome());
            pstmt.setString(3, persona.getIndirizzo());
            pstmt.setString(4, persona.getTelefono());
            
            if (persona.getEta() != null) {
                pstmt.setInt(5, persona.getEta());
            } else {
                pstmt.setNull(5, Types.INTEGER);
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
        String sql = "UPDATE persone SET nome = ?, cognome = ?, indirizzo = ?, telefono = ?, eta = ? WHERE id = ?";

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
            pstmt.executeUpdate();
        }
    }

    @Override
    public void delete(Persona persona) throws Exception {
        String sql = "DELETE FROM persone WHERE id = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, persona.getId());
            pstmt.executeUpdate();
        }
    }
}
