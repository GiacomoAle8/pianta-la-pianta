package com.example.piantalapianta3;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;

public class SchermataCreaPartitaController {

    @FXML
    private TextField codicePartitaField;

    @FXML
    private Button creaPartitaButton;

    @FXML
    private Button logoutButton;

    @FXML
    private void handleCreaPartitaButtonClick() {
        // Logica da eseguire quando viene premuto il pulsante "Crea Partita"
        String codicePartita = codicePartitaField.getText();
        System.out.println("Crea Partita: " + codicePartita);
        // Cambia la scena alla nuova schermata
        try {
            HelloApplication.changeScene("SchermataCreaPartita.fxml");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        // Puoi aggiungere ulteriore logica qui
    }

    @FXML
    private void handleLogoutButtonClick() {
        // Logica da eseguire quando viene premuto il pulsante "Logout"
        System.out.println("Logout");
        // Puoi aggiungere ulteriore logica qui
    }

    // Altri metodi e logica del controller

}
