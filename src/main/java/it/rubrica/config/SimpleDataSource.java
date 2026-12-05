package it.rubrica.config;

import javax.sql.DataSource;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.util.logging.Logger;

/**
 * Semplice implementazione di DataSource.
 */
public class SimpleDataSource implements DataSource {
    private final Properties props;

    public SimpleDataSource(Properties props) {
        this.props = props;
    }

    @Override
    public Connection getConnection() throws SQLException {
        // Costruzione URL JDBC partendo dai parametri forniti dall'utente
        String url = String.format("jdbc:mysql://%s:%s/rubrica", 
                props.getProperty("db.host"), 
                props.getProperty("db.port"));
        
        return DriverManager.getConnection(
                url,
                props.getProperty("db.user"),
                props.getProperty("db.password")
        );
    }

    @Override
    public Connection getConnection(String username, String password) throws SQLException {
        String url = String.format("jdbc:mysql://%s:%s/rubrica", 
                props.getProperty("db.host"), 
                props.getProperty("db.port"));
        
        return DriverManager.getConnection(url, username, password);
    }

    @Override
    public PrintWriter getLogWriter() {
        return null;
    }

    @Override
    public void setLogWriter(PrintWriter out) {
    }

    @Override
    public void setLoginTimeout(int seconds) {
    }

    @Override
    public int getLoginTimeout() {
        return 0;
    }

    @Override
    public Logger getParentLogger() {
        return null;
    }

    @Override 
    public <T> T unwrap(Class<T> iface) {
        return null; 
    }
    
    @Override 
    public boolean isWrapperFor(Class<?> iface) {
        return false; 
    }
}
