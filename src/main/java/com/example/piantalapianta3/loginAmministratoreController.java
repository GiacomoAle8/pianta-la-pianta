package com.example.piantalapianta3;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;




public class loginAmministratoreController {
    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button enterButton;

    // Aggiungi qui i metodi e la logica necessari
    @FXML
    private void handleEnterButtonClick() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        // Aggiungi qui la logica di autenticazione
        boolean authenticationSuccessful = authenticate(username, password);

        if (authenticationSuccessful) {
            // Carica la nuova schermata
            loadNewScreen();
        } else {
            // Mostra un messaggio di errore o gestisci diversamente l'autenticazione fallita
            System.out.println("Autenticazione fallita. Inserisci correttamente le credenziali.");
        }
    }

    private boolean authenticate(String username, String password) {
        // Aggiungi qui la tua logica di autenticazione
        // Restituisci true se l'autenticazione è riuscita, altrimenti false
        return username.equals("amministratore") && password.equals("Pianta");
    }

    private void loadNewScreen() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("SceltaModalitaPartite.fxml"));
            Scene newScene = new Scene(loader.load());
            Stage currentStage = (Stage) enterButton.getScene().getWindow();
            currentStage.setScene(newScene);
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Errore durante il caricamento della nuova schermata: " + e.getMessage());
        }
    }
}