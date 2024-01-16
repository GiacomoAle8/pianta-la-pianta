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
    @FXML
    private AnchorPane rootPane;

    @FXML
    private Label label;

    @FXML
    private Button partitaClassicaButton;

    @FXML
    private Button torneoButton;

    @FXML
    private void cambiaScena(javafx.event.ActionEvent event) {
        try {
            if (event.getSource() == partitaClassicaButton) {
                // Carica la schermata GestioneGiocatori.fxml per la Partita Classica
                loadGestioneGiocatori(3); // Passa il numero di giocatori desiderato
            } else if (event.getSource() == torneoButton) {
                // Carica la schermata simile a GestioneGiocatori.fxml per il Torneo (con 1-9 giocatori)
                loadSchermataTorneo(9); // Passa il numero massimo di giocatori per il Torneo
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Errore durante il caricamento della nuova schermata: " + e.getMessage());
        }
    }

    private void loadGestioneGiocatori(int maxGiocatori) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("GestioneGiocatori.fxml"));
        Scene newScene = new Scene(loader.load());
        Stage currentStage = (Stage) rootPane.getScene().getWindow();
        currentStage.setScene(newScene);

        // Passa il numero massimo di giocatori alla nuova schermata
        GestioneGiocatoriController controller = loader.getController();
        controller.setMaxGiocatori(maxGiocatori);
    }
    private void loadSchermataTorneo(int maxGiocatori) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("SchermataTorneo.fxml"));
        Scene newScene = new Scene(loader.load());
        Stage currentStage = (Stage) rootPane.getScene().getWindow();
        currentStage.setScene(newScene);

        // Passa il numero massimo di giocatori alla nuova schermata
        SchermataTorneoController controller = loader.getController();
        controller.setMaxGiocatori(maxGiocatori);
    }
}
