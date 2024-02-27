package com.example.piantalapianta3;

import javafx.fxml.FXML;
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
//import javafx.scene.control.Alert;
//import javafx.scene.control.Alert.AlertType;
//import javafx.scene.control.Label;
import javafx.scene.text.Text;


public class loginAmministratoreController {
    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button enterButton;

    /*@FXML
    private Label errorLabel;*/

    @FXML
    private Text errorText;

    // Aggiungi qui i metodi e la logica necessari
    @FXML
    private void handleEnterButtonClick() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        // Aggiungi qui la logica di autenticazione
        boolean authenticationSuccessful = authenticate(username, password);

        if (authenticationSuccessful) {
            // Carica la nuova schermata
            loadSceltaModalitaPartite();
        } else {
            // Mostra un messaggio di errore o gestisci diversamente l'autenticazione fallita
            //System.out.println("Autenticazione fallita. Inserisci correttamente le credenziali.");
            //showError("Errore di autenticazione", "Username o password errati. Riprova.");
            //errorLabel.setText("Username o password errati. Riprova.");
            errorText.setText("Username o password errati. Riprova.");
        }
    }

   /* private void showError(String title, String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }*/

    private boolean authenticate(String username, String password) {
        // Aggiungi qui la tua logica di autenticazione
        // Restituisci true se l'autenticazione è riuscita, altrimenti false
        return username.equals("amministratore") && password.equals("Pianta");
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

    // Metodo per gestire il clic del bottone "Indietro"
    @FXML
    public void handleBtnIndietro(ActionEvent event) {
        // Recupera la finestra attuale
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
