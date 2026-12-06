package it.rubrica.repository;

import it.rubrica.model.Utente;
import javax.sql.DataSource;
import java.sql.*;
import java.util.Optional;

/**
 * Implementazione di UtenteRepository che utilizza JDBC per la persistenza su database.
 */
public class JdbcUtenteRepository implements UtenteRepository {
    private final DataSource dataSource;

    /**
     * Crea un nuovo JdbcUtenteRepository.
     * 
     * @param dataSource la sorgente di dati per il database
     */
    public JdbcUtenteRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Optional<Utente> findByUsername(String username) throws Exception {
        String sql = "SELECT id, username, password FROM utenti WHERE username = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Utente utente = new Utente(
                            rs.getInt("id"),
                            rs.getString("username"),
                            rs.getString("password")
                    );
                    return Optional.of(utente);
                }
            }
        }
        return Optional.empty();
    }
}
