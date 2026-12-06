package it.rubrica;

import it.rubrica.config.ConfigLoader;
import it.rubrica.config.SimpleDataSource;
import it.rubrica.model.Persona;
import it.rubrica.model.Utente;
import it.rubrica.repository.JdbcPersonaRepository;
import it.rubrica.repository.JdbcUtenteRepository;
import it.rubrica.repository.PersonaRepository;
import it.rubrica.repository.UtenteRepository;
import it.rubrica.service.GestoreContatti;
import it.rubrica.service.GestoreUtente;
import it.rubrica.view.EditorPersonaDialog;
import it.rubrica.view.LoginFrame;
import it.rubrica.view.MainFrame;

import javax.sql.DataSource;
import javax.swing.*;
import java.util.Properties;

/**
 * Classe principale e punto d'ingresso dell'applicazione Rubrica.
 * Inizializza il repository JDBC, i servizi e avvia l'interfaccia grafica tramite login.
 */
public class Main {

    private static final String CONFIG_FILE = "credenziali_database.properties";

    /**
     * Metodo main che avvia l'applicazione.
     * 
     * @param args argomenti passati alla riga di comando (non utilizzati)
     */
    public static void main(String[] args) {
        try {
            // 1. Caricamento configurazione database dal file esterno
            Properties props = ConfigLoader.loadProperties(CONFIG_FILE);

            // 2. Inizializzazione DataSource e Repository
            DataSource dataSource = new SimpleDataSource(props);
            UtenteRepository utenteRepository = new JdbcUtenteRepository(dataSource);

            // 3. Inizializzazione dei servizi
            GestoreUtente gestioneUtente = new GestoreUtente(utenteRepository);
            
            // 5. Lancio della GUI tramite Login
            SwingUtilities.invokeLater(() -> {
                LoginFrame loginFrame = new LoginFrame(gestioneUtente, utente -> {
                    // Questa parte viene eseguita solo se il login ha successo
                    showMainFrame(dataSource, utente);
                });
                loginFrame.setVisible(true);
            });

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Errore fatale durante l'avvio dell'applicazione: " + e.getMessage());
        }
    }

    /**
     * Crea e mostra la MainFrame con tutta la sua logica.
     * 
     * @param dataSource la sorgente di dati per il database
     * @param utente l'utente che ha effettuato il login
     */
    private static void showMainFrame(DataSource dataSource, Utente utente) {
        // Inizializzazione scoped dei repository e dei servizi
        PersonaRepository personaRepository = new JdbcPersonaRepository(dataSource, utente.getId());
        GestoreContatti gestore = new GestoreContatti(personaRepository);
        
        try {
            gestore.caricaContatti();
        } catch (Exception e) {
            System.err.println("Errore nel caricamento dei contatti: " + e.getMessage());
        }

        MainFrame frame = new MainFrame(gestore);

        // Implementazione funzione "Nuovo"
        frame.setNuovoActionListener(e -> {
            EditorPersonaDialog dialog = new EditorPersonaDialog(frame, null);
            dialog.setVisible(true);
            if (dialog.wasSaved()) {
                try {
                    Persona p = dialog.getPersona();
                    gestore.aggiungiPersona(p);
                    frame.aggiornaTabella();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage(), "Errore", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Implementazione funzione "Modifica"
        frame.setModificaActionListener(e -> {
            int row = frame.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(frame, "Per modificare è necessario selezionare prima una persona.", "Errore", JOptionPane.WARNING_MESSAGE);
            } else {
                Persona pOriginale = gestore.getPersona(row);
                EditorPersonaDialog dialog = new EditorPersonaDialog(frame, pOriginale);
                dialog.setVisible(true);
                if (dialog.wasSaved()) {
                    try {
                        Persona pModificato = dialog.getPersona();
                        gestore.modificaPersona(row, pModificato);
                        frame.aggiornaTabella();
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frame, ex.getMessage(), "Errore", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        // Implementazione funzione "Elimina"
        frame.setEliminaActionListener(e -> {
            int row = frame.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(frame, "Per eliminare è necessario selezionare prima una persona.", "Errore", JOptionPane.WARNING_MESSAGE);
            } else {
                Persona p = gestore.getPersona(row);
                int confirm = JOptionPane.showConfirmDialog(frame, 
                    "Eliminare la persona " + p.getNome() + " " + p.getCognome() + "?", 
                    "Conferma Eliminazione", 
                    JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        gestore.eliminaPersona(row);
                        frame.aggiornaTabella();
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frame, ex.getMessage(), "Errore", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        frame.setVisible(true);
    }
}
