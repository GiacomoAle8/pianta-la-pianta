package com.example.piantalapianta3;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class PartitaFinitaController implements Initializable {
    @FXML
    private Label vincitore;
    //private static int giocatoreVicenteIndex = 0;

    private static String vincitoreFinale = CampoGiocoController.getGiocatoreVincente();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        vincitore.setText(vincitoreFinale);
        ModificaLeaderBoard mod = new ModificaLeaderBoard();
        mod.aggiornaDatiVincitore(vincitoreFinale);
    }

    // Metodo per cambiare la scena
    @FXML
    public void handleLeaderBoard(ActionEvent event) {
        try {
            // Carica il file FXML della nuova schermata
            FXMLLoader loader = new FXMLLoader(getClass().getResource("LeaderBoard.fxml"));
            Parent root = loader.load();
            // Configura la scena
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);

//            // Chiudi la finestra corrente (pagina iniziale)
//            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
//            currentStage.close();
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void HandleTornaHome(ActionEvent event) {


        // Ottieni il riferimento al pulsante premuto
        Node sourceNode = (Node) event.getSource();

        // Ottieni il riferimento alla finestra principale (Stage)
        Stage stage = (Stage) sourceNode.getScene().getWindow();

        // Carica il file FXML della nuova scena (PrimaPagina.fxml)
        Parent root = null;
        String fxmlFileName = "PrimaPagina.fxml";

        try {
            // Utilizza il percorso relativo al file FXML rispetto al file del controller
            root = FXMLLoader.load(getClass().getResource(fxmlFileName));
            // Crea una nuova scena con il layout caricato
            Scene scene = new Scene(root);
            // Imposta la nuova scena sulla finestra principale (Stage)
            stage.setScene(scene);
            // Mostra la finestra
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            // Gestisci eventuali eccezioni durante il caricamento del nuovo file FXML
        }
    }




}
