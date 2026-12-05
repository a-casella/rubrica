package it.rubrica.view;

import it.rubrica.exception.ValidationException;
import it.rubrica.model.Persona;

import javax.swing.*;
import java.awt.*;

/**
 * EditorPersonaDialog è una finestra modale che permette di inserire o modificare
 * i dati di una persona.
 */
public class EditorPersonaDialog extends JDialog {
    private JTextField txtNome;
    private JTextField txtCognome;
    private JTextField txtIndirizzo;
    private JTextField txtTelefono;
    private JSpinner spnEta;
    private JButton btnSalva;
    private JButton btnAnnulla;

    private boolean saved = false;

    /**
     * Crea la finestra di dialogo per l'inserimento o la modifica.
     * 
     * @param parent il frame genitore
     * @param persona la persona da modificare, oppure null se si sta inserendo una nuova persona
     */
    public EditorPersonaDialog(JFrame parent, Persona persona) {
        super(parent, true);

        setTitle(persona == null ? "Nuova Persona" : "Modifica Persona");
        setSize(300, 350);
        setLocationRelativeTo(parent);
        setLayout(new GridBagLayout());
        setResizable(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;

        // Nome
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 1;
        add(new JLabel("Nome:"), gbc);
        gbc.gridx = 1;
        txtNome = new JTextField(15);
        add(txtNome, gbc);
        row++;

        // Cognome
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 1;
        add(new JLabel("Cognome:"), gbc);
        gbc.gridx = 1;
        txtCognome = new JTextField(15);
        add(txtCognome, gbc);
        row++;

        // Indirizzo
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 1;
        add(new JLabel("Indirizzo:"), gbc);
        gbc.gridx = 1;
        txtIndirizzo = new JTextField(15);
        add(txtIndirizzo, gbc);
        row++;

        // Telefono
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 1;
        add(new JLabel("Telefono:"), gbc);
        gbc.gridx = 1;
        txtTelefono = new JTextField(15);
        add(txtTelefono, gbc);
        row++;

        // Età
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 1;
        add(new JLabel("Età:"), gbc);
        gbc.gridx = 1;
        spnEta = new JSpinner(new SpinnerNumberModel(0, 0, 150, 1));
        add(spnEta, gbc);
        row++;

        // Pre-compilazione (se stiamo modificando una persona esistente nella rubrica)
        if (persona != null) {
            txtNome.setText(persona.getNome());
            txtCognome.setText(persona.getCognome());
            txtIndirizzo.setText(persona.getIndirizzo());
            txtTelefono.setText(persona.getTelefono());
            spnEta.setValue(persona.getEta());
        }

        // Bottoni
        JPanel panelBottoni = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnSalva = new JButton("Salva");
        btnAnnulla = new JButton("Annulla");
        panelBottoni.add(btnSalva);
        panelBottoni.add(btnAnnulla);

        gbc.gridx = 0;
        gbc.gridy = row++;
        gbc.gridwidth = 2;
        add(panelBottoni, gbc);

        // Listener per i bottoni
        btnSalva.addActionListener(e -> {
            saved = true;
            dispose();
        });
        btnAnnulla.addActionListener(e -> {
            saved = false;
            dispose();
        });
    }

    /**
     * Restituisce un nuovo oggetto Persona basato sui campi di input.
     * 
     * @return la nuova Persona creata
     * @throws ValidationException se i campi obbligatori (nome, cognome, telefono) sono vuoti
     */
    public Persona getPersona() throws ValidationException {
        String nome = txtNome.getText().trim();
        String cognome = txtCognome.getText().trim();
        String indirizzo = txtIndirizzo.getText().trim();
        String telefono = txtTelefono.getText().trim();
        int eta = (int) spnEta.getValue();

        // Validazione campi obbligatori
        if (nome.isEmpty()) {
            throw new ValidationException("Il campo Nome è obbligatorio.");
        }
        if (cognome.isEmpty()) {
            throw new ValidationException("Il campo Cognome è obbligatorio.");
        }
        if (telefono.isEmpty()) {
            throw new ValidationException("Il campo Telefono è obbligatorio.");
        }

        // Campi opzionali (l'indirizzo può essere vuoto)
        return new Persona(nome, cognome, indirizzo, telefono, eta);
    }

    /**
     * Verifica se l'utente ha cliccato sul bottone "Salva".
     * 
     * @return true se i dati sono stati salvati, false altrimenti
     */
    public boolean wasSaved() {
        return saved;
    }
}
