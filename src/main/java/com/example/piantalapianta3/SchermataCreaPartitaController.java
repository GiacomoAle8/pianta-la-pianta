package com.example.piantalapianta3;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import java.util.Random;

import java.io.IOException;

public class SchermataCreaPartitaController {

    @FXML
    private TextField codicePartitaField;

    private Button GeneraCodice;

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
        // Chiudi l'applicazione
        System.exit(0);
        // Puoi aggiungere ulteriore logica qui
    }



 @FXML
 private void generaCodice() {
        // Logica per generare un codice casuale
        String codiceGenerato = generareCodiceCasuale();

        // Imposta il codice generato nel TextField
        codicePartitaField.setText(codiceGenerato);
    }

    private String generareCodiceCasuale() {
        // Lunghezza del codice desiderata
        int lunghezzaCodice = 6;

        // Caratteri possibili per il codice
        String caratteriPossibili = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

        // Creazione del generatore di numeri casuali
        Random random = new Random();

        // Genera il codice casuale
        StringBuilder codiceCasuale = new StringBuilder();
        for (int i = 0; i < lunghezzaCodice; i++) {
            int index = random.nextInt(caratteriPossibili.length());
            char carattereCasuale = caratteriPossibili.charAt(index);
            codiceCasuale.append(carattereCasuale);
        }

        return codiceCasuale.toString();
    }
}

    // Altri metodi e logica del controller


