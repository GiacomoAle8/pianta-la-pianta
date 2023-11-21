package com.example.piantalapianta3;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.net.URL;
import java.util.Random;

import java.io.IOException;
import java.util.ResourceBundle;

public class GestioneGiocatoriController implements Initializable {

    @FXML
    private TextField codicePartitaField;

    @FXML
    private Button GeneraCodice;

    @FXML
    private Button logoutButton;

    @FXML
    private ChoiceBox<Integer> numeroGiocatori;

    private Integer[] n_Partecipanti = {1,2,3};

    public void initialize(URL arg0, ResourceBundle arg1){
        numeroGiocatori.getItems().addAll(n_Partecipanti);

    }





    @FXML
    private void handleCreaPartitaButtonClick() {
        // Logica da eseguire quando viene premuto il pulsante "Crea Partita"
        String codicePartita = codicePartitaField.getText();
        System.out.println("Crea Partita: " + codicePartita);
        // Cambia la scena alla nuova schermata
        try {
            HelloApplication.changeScene("GestioneGiocatori.fxml");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        // Puoi aggiungere ulteriore logica qui
    }


    @FXML
    private void logOut(ActionEvent event) {
        // Ottieni il riferimento al pulsante premuto
        Node sourceNode = (Node) event.getSource();

        // Ottieni il riferimento alla finestra principale (Stage)
        Stage stage = (Stage) sourceNode.getScene().getWindow();

        // Carica il file FXML della nuova scena (RegistrazioniGiocatori.fxml)
        Parent root = null;
        String fxmlFileName = "RegistrazioneGiocatori.fxml";

        try {
            // Utilizza il percorso relativo al file FXML rispetto al file del controller
            root = FXMLLoader.load(getClass().getResource(fxmlFileName));
        } catch (IOException e) {
            e.printStackTrace();
            // Gestisci eventuali eccezioni durante il caricamento del nuovo file FXML
        }

        // Crea una nuova scena con il nuovo layout e la imposta sulla finestra principale
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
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


