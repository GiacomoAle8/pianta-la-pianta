package com.example.piantalapianta3;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.util.Optional;

public class AccessoGiocatoriController {
    private static final String FILE_GIOCATORI = "giocatori.txt"; //Leaderboard

    @FXML private TextField codiceField;

    @FXML private Button tornaIndietro;

    @FXML private Button iniziaPartita;
    private List<Partecipante> listaGiocatoriPartita;
    private GestioneGiocatoriController gestioneGiocatoriController;
    private String codicePartitaGenerato = "";


    public void initialize(){
        // Creare un'istanza di GestioneGiocatoriController
        gestioneGiocatoriController = new GestioneGiocatoriController();
        // Ottenere la lista dei giocatori dalla classe GestioneGiocatoriController
        listaGiocatoriPartita = gestioneGiocatoriController.getListaGiocatoriPartita();
       // codicePartitaGenerato = gestioneGiocatoriController.getCodicePartitaGenerato();
          codicePartitaGenerato = gestioneGiocatoriController.getCodicePartitaGenerato();
          System.out.println(codicePartitaGenerato);
    }
    @FXML
    public void tornaIndietro(ActionEvent event) {
        try {
            // Carica la vista precedente da un file FXML
            FXMLLoader loader = new FXMLLoader(getClass().getResource("PrimaPagina.fxml"));
            Parent root = loader.load();

            // Configura la scena
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);

            // Chiudi la finestra corrente (AccessoGiocatori)
            Stage currentStage = (Stage) tornaIndietro.getScene().getWindow();
            currentStage.close();

            // Mostra la nuova finestra della vista precedente
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


     @FXML public void iniziaPartita(ActionEvent event) {
        // Ottieni il codice inserito dall'utente
        String codiceInserito = codiceField.getText().trim();

        // Controlla se il codice inserito corrisponde al codice generato
        if (codiceInserito.equals(codicePartitaGenerato)) {
            try {
                // Carica la vista del gioco da un file FXML
                FXMLLoader loader = new FXMLLoader(getClass().getResource("campoGioco.fxml"));
                Parent root = loader.load();

                // Configura la scena
                Scene scene = new Scene(root);
                Stage stage = new Stage();
                stage.setScene(scene);

                // Chiudi la finestra corrente (AccessoGiocatori)
                Stage currentStage = (Stage) iniziaPartita.getScene().getWindow();
                currentStage.close();

                // Mostra la nuova finestra del gioco
                stage.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            // Mostra un messaggio di errore se il codice inserito non è corretto
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Errore");
            alert.setHeaderText(null);
            alert.setContentText("Codice partita non valido. Inserisci un codice corretto.");
            alert.showAndWait();
        }
    }

}
