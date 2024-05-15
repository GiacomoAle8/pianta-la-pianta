package com.example.piantalapianta3;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.io.IOException;

public class PrimaPaginaController {
    @FXML
    private Button amministratore0;


    @FXML
    private Button giocatore;
    @FXML private Button handleLeaderBoard;

    @FXML
    void handleBtnAmministratore(ActionEvent event) {
        // Metodo chiamato quando viene cliccato il pulsante Amministratore
        try {
            // Carica la vista dell'amministratore da un file FXML
            FXMLLoader loader = new FXMLLoader(getClass().getResource("SchermataLogin.fxml"));
            Parent root = loader.load();

            // Configura la scena
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);


            // Chiudi la finestra corrente (pagina iniziale)
            Stage currentStage = (Stage) amministratore0.getScene().getWindow();
            currentStage.close();

            // Mostra la nuova finestra dell'amministratore
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleBtnGiocatore(ActionEvent event) {
        try {
            // Carica la vista del giocatore da un file FXML
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Accesso_Giocatori.fxml"));
            Parent root = loader.load();

            // Configura la scena
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);

            // Chiudi la finestra corrente (pagina iniziale)
            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            currentStage.close();

            // Mostra la nuova finestra del giocatore
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
            // Gestisci eventuali eccezioni durante il caricamento della vista del giocatore
        }
    }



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

            // Chiudi la finestra corrente (pagina iniziale)
//            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
//            currentStage.close();
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }



    @FXML
    public void handleRegole(ActionEvent event) {
        try {
            // Carica il file FXML della nuova schermata
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Regole.fxml"));
            Parent root = loader.load();
            // Configura la scena
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);

            // Chiudi la finestra corrente
//            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
//            currentStage.close();
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
