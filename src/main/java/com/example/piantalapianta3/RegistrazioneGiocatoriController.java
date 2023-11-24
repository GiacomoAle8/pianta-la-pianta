package com.example.piantalapianta3;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class RegistrazioneGiocatoriController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button aggiungiButton;

    @FXML
    private Button iniziaPartitaButton;

    @FXML
    private void initialize() {
        // Inizializzazione, se necessario
    }

    @FXML
    private void handleAggiungiButtonAction() {
        // Gestisci l'azione del pulsante "Aggiungi" qui
        String username = usernameField.getText();
        String password = passwordField.getText();
        // Esegui le azioni necessarie con i dati inseriti
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
    }

    @FXML
    private void handleIniziaPartitaButtonAction() {
        // Gestisci l'azione del pulsante "IniziaPartita" qui
        System.out.println("Pulsante 'IniziaPartita' premuto");
    }
}

