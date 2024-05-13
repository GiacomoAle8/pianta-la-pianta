package com.example.piantalapianta3;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class SceltaModalitaPartiteController {
    @FXML private AnchorPane rootPane;
    @FXML private Button partitaClassicaButton;
    @FXML private Button torneoButton;
    @FXML private Button caricaPartitaButton;
    @FXML private Button gestisciGiocatori;

    @FXML
    private void cambiaScena(javafx.event.ActionEvent event) {
        try {
            String fxmlFileName = "";

            // Determina quale pulsante è stato premuto e imposta il file FXML di conseguenza
            if (event.getSource() == partitaClassicaButton) {
                fxmlFileName = "GestioneGiocatori.fxml";
            } else if (event.getSource() == torneoButton) {
                fxmlFileName = "SchermataTorneo.fxml";
            } else if (event.getSource() == caricaPartitaButton) {
                fxmlFileName = "CaricaPartita.fxml";
            } else if (event.getSource() == gestisciGiocatori) {
                fxmlFileName = "GestisciGiocatori.fxml";
            }

            // Carica la scena corrispondente
            loadScene(fxmlFileName);

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Errore durante il caricamento della nuova schermata: " + e.getMessage());
        }
    }

    private void loadScene(String fxmlFileName) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFileName));
        Scene newScene = new Scene(loader.load());
        Stage currentStage = (Stage) rootPane.getScene().getWindow();
        currentStage.setScene(newScene);
    }


}

