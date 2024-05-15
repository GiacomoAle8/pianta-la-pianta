package com.example.piantalapianta3;


import javafx.event.ActionEvent;
import javafx.application.Platform;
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
    private void chiudiApplicazione(ActionEvent event) {
        Platform.exit();
    }




}
