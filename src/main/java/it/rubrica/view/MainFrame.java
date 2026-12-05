package it.rubrica.view;

import it.rubrica.service.GestoreContatti;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * MainFrame rappresenta la finestra principale dell'applicazione Rubrica.
 * Gestisce la visualizzazione della tabella dei contatti e i controlli principali.
 */
public class MainFrame extends JFrame {
    private GestoreContatti gestore;
    private JTable tabella;
    private DefaultTableModel tableModel;
    private JButton btnNuovo;
    private JButton btnModifica;
    private JButton btnElimina;

    /**
     * Crea la finestra principale.
     * 
     * @param gestore l'istanza del servizio che gestisce i contatti
     */
    public MainFrame(GestoreContatti gestore) {
        this.gestore = gestore;

        setTitle("Rubrica");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Configurazione tabella
        String[] colonne = {"Nome", "Cognome", "Telefono"};
        tableModel = new DefaultTableModel(colonne, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabella = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tabella);
        add(scrollPane, BorderLayout.CENTER);

        JToolBar toolBar = new JToolBar();
        // Impedisce di trascinare la toolbar
        toolBar.setFloatable(false);
        btnNuovo = new JButton("Nuovo");
        btnModifica = new JButton("Modifica");
        btnElimina = new JButton("Elimina");

        // Caricamento icone
        try {
            // Per btnNuovo
            java.net.URL urlAdd = getClass().getResource("/icons/add.png");
            if (urlAdd != null) btnNuovo.setIcon(new ImageIcon(urlAdd));

            // Per btnModifica
            java.net.URL urlEdit = getClass().getResource("/icons/edit.png");
            if (urlEdit != null) btnModifica.setIcon(new ImageIcon(urlEdit));

            // Per btnElimina
            java.net.URL urlDelete = getClass().getResource("/icons/delete.png");
            if (urlDelete != null) btnElimina.setIcon(new ImageIcon(urlDelete));
            
        } catch (Exception e) {
            System.err.println("Errore nel caricamento delle icone: " + e.getMessage());
        }

        toolBar.add(btnNuovo);
        toolBar.add(btnModifica);
        toolBar.add(btnElimina);
        add(toolBar, BorderLayout.NORTH);

        // Caricamento dati iniziale
        aggiornaTabella();
    }

    /**
     * Aggiorna il modello della tabella con i contatti correnti dal gestore.
     */
    public void aggiornaTabella() {
        tableModel.setRowCount(0);
        gestore.getContatti().forEach(p -> {
            Object[] riga = {p.getNome(), p.getCognome(), p.getTelefono()};
            tableModel.addRow(riga);
        });
    }

    public void setNuovoActionListener(ActionListener listener) {
        btnNuovo.addActionListener(listener);
    }

    public void setModificaActionListener(ActionListener listener) {
        btnModifica.addActionListener(listener);
    }

    public void setEliminaActionListener(ActionListener listener) {
        btnElimina.addActionListener(listener);
    }

    /**
     * Restituisce l'indice della riga selezionata nella tabella.
     * 
     * @return l'indice della riga, o -1 se nessuna riga è selezionata
     */
    public int getSelectedRow() {
        return tabella.getSelectedRow();
    }
}
