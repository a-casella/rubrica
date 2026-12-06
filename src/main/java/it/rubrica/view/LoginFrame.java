package it.rubrica.view;

import it.rubrica.model.Utente;
import it.rubrica.service.GestoreUtente;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.function.Consumer;

/**
 * LoginFrame rappresenta la finestra di login per l'applicazione Rubrica.
 * Permette all'utente di inserire le proprie credenziali per accedere.
 */
public class LoginFrame extends JFrame {
    private final GestoreUtente gestioneUtente;
    private final Consumer<Utente> onLoginSuccess;

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    /**
     * Crea la finestra di login.
     * 
     * @param gestioneUtente il servizio per l'autenticazione
     * @param onLoginSuccess la callback da eseguire se il login ha successo, passando l'utente autenticato
     */
    public LoginFrame(GestoreUtente gestioneUtente, Consumer<Utente> onLoginSuccess) {
        this.gestioneUtente = gestioneUtente;
        this.onLoginSuccess = onLoginSuccess;

        setTitle("Login - Rubrica");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(350, 200);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Username
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;
        txtUsername = new JTextField(15);
        add(txtUsername, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        txtPassword = new JPasswordField(15);
        add(txtPassword, gbc);

        // Bottone Login
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        btnLogin = new JButton("LOGIN");
        add(btnLogin, gbc);

        // Evento Login
        btnLogin.addActionListener(new LoginActionListener());
        
        // Permette l'invio con il tasto Enter
        getRootPane().setDefaultButton(btnLogin);
    }

    private class LoginActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = txtUsername.getText().trim();
            String password = new String(txtPassword.getPassword());

            try {
                gestioneUtente.autentica(username, password).ifPresentOrElse(
                        utente -> {
                            onLoginSuccess.accept(utente);
                            dispose();
                        },
                        () -> JOptionPane.showMessageDialog(LoginFrame.this,
                                "Credenziali errate!", "Errore Login",
                                JOptionPane.ERROR_MESSAGE)
                );
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(LoginFrame.this, 
                        "Errore durante l'autenticazione: " + ex.getMessage(), 
                        "Errore", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }
}
