package com.example.piantalapianta3;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.Parent;

public class loginAmministratoreController {
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Button enterButton;

    @FXML
    private void handleEnterButtonClick() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        //logica di autenticazione
        boolean authenticationSuccessful = authenticate(username, password);
        if (authenticationSuccessful) {
            //Carica la nuova schermata
            loadSceltaModalitaPartite();
        } else {
            //Mostra un messaggio di errore o gestisci diversamente l'autenticazione fallita
            mostraMessaggioErrore("Username o password errati");
        }
    }

    private void mostraMessaggioErrore(String messaggio) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Errore");
        alert.setHeaderText(null);
        alert.setContentText(messaggio);
        alert.showAndWait();
    }

    private boolean authenticate(String username, String password) {
        //Restituisce true se l'autenticazione è riuscita, altrimenti false
        return username.equals("admin") && password.equals("Pianta");
    }

    private void loadSceltaModalitaPartite() {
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


    @FXML
    public void handleBtnIndietro(ActionEvent event) {

        Stage stageAttuale = (Stage) ((Node) event.getSource()).getScene().getWindow();

        try {
            // Carica la schermata precedente
            FXMLLoader loader = new FXMLLoader(getClass().getResource("PrimaPagina.fxml"));
            Parent root = loader.load();

            // Crea una nuova scena
            Scene scene = new Scene(root);

            // Ottieni la finestra della schermata precedente dal loader
            Stage stagePrecedente = new Stage();
            stagePrecedente.setScene(scene);

            // Chiudi la finestra attuale
            stageAttuale.close();

            // Mostra la finestra della schermata precedente
            stagePrecedente.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}