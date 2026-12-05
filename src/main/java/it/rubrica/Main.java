package it.rubrica;

import it.rubrica.exception.ValidationException;
import it.rubrica.model.Persona;
import it.rubrica.service.GestoreContatti;
import it.rubrica.view.EditorPersonaDialog;
import it.rubrica.view.MainFrame;

import javax.swing.*;

/**
 * Classe principale e punto d'ingresso dell'applicazione Rubrica.
 * Inizializza il servizio che gestisce i contatti, carica i dati e avvia l'interfaccia grafica.
 */
public class Main {
    /**
     * Metodo main che avvia l'applicazione.
     * 
     * @param args argomenti passati alla riga di comando (non utilizzati)
     */
    public static void main(String[] args) {
        // Inizializzazione del servizio
        GestoreContatti gestore = new GestoreContatti();
        
        // Caricamento dati iniziali all'avvio come da requisito
        gestore.caricaDaFile("informazioni.txt");

        // Lancio della GUI sul thread corretto (Event Dispatch Thread)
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
                        saveFileAsync(gestore, frame);
                    } catch (ValidationException ex) {
                        JOptionPane.showMessageDialog(frame, ex.getMessage(), "Errore Validazione", JOptionPane.ERROR_MESSAGE);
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
                            saveFileAsync(gestore, frame);
                        } catch (ValidationException ex) {
                            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Errore Validazione", JOptionPane.ERROR_MESSAGE);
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
                        gestore.eliminaPersona(row);
                        saveFileAsync(gestore, frame);
                    }
                }
            });

            frame.setVisible(true);
        });
    }

    /**
     * Esegue il salvataggio dei dati in un thread separato per non bloccare la GUI.
     * 
     * @param gestore l'istanza del servizio da utilizzare per il salvataggio
     * @param frame il frame principale per aggiornare la tabella al termine
     */
    private static void saveFileAsync(GestoreContatti gestore, MainFrame frame) {
        // Utilizzo di SwingWorker per eseguire il salvataggio in un thread separato
        // e mantenere la GUI reattiva durante l'operazione di I/O
        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() {
                gestore.salvaSuFile("informazioni.txt");
                return null;
            }

            @Override
            protected void done() {
                frame.aggiornaTabella();
            }
        }.execute();
    }
}
