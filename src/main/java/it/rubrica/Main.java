package it.rubrica;

import it.rubrica.config.ConfigLoader;
import it.rubrica.config.SimpleDataSource;
import it.rubrica.model.Persona;
import it.rubrica.repository.JdbcPersonaRepository;
import it.rubrica.repository.PersonaRepository;
import it.rubrica.service.GestoreContatti;
import it.rubrica.view.EditorPersonaDialog;
import it.rubrica.view.MainFrame;

import javax.sql.DataSource;
import javax.swing.*;
import java.util.Properties;

/**
 * Classe principale e punto d'ingresso dell'applicazione Rubrica.
 * Inizializza il repository JDBC, il servizio e avvia l'interfaccia grafica.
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
            PersonaRepository repository = new JdbcPersonaRepository(dataSource);

            // 3. Inizializzazione del servizio
            GestoreContatti gestore = new GestoreContatti(repository);
            
            // 4. Caricamento dati iniziali
            gestore.caricaContatti();

            // 5. Lancio della GUI
            SwingUtilities.invokeLater(() -> {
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
            });

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Errore fatale durante l'avvio dell'applicazione: " + e.getMessage());
        }
    }
}
