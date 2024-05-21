package com.example.piantalapianta3;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class SceltaModalitaPartiteController {
    @FXML
    private AnchorPane rootPane;
    @FXML
    private Button partitaClassicaButton;
    @FXML
    private Button torneoButton;
    @FXML
    private Button caricaPartitaButton;
    @FXML
    private Button gestisciGiocatori;
    @FXML
    private Button caricaTorneoButton;
    public static int indice = 0;

    @FXML
    private void cambiaScena(javafx.event.ActionEvent event) {
        try {
            String fxmlFileName = "";

            // Determina quale pulsante è stato premuto e imposta il file FXML di conseguenza
            if (event.getSource() == partitaClassicaButton) {
                fxmlFileName = "GestioneGiocatori.fxml";
                CampoGiocoController.indiceModalitaPartita = 0;
            } else if (event.getSource() == torneoButton) {
                fxmlFileName = "SchermataTorneo.fxml";
                // CampoGiocoController.indiceModalitaPartita  = 2;
            } else if (event.getSource() == caricaPartitaButton) {
                fxmlFileName = "CaricaPartita.fxml";
                CampoGiocoController.indiceModalitaPartita = 1;
            }else if (event.getSource()==caricaTorneoButton){
                fxmlFileName="CaricaTorneo.fxml";
            }else if (event.getSource() == gestisciGiocatori) {
                fxmlFileName = "Elimina_Modifica_Giocatore.fxml";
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

//    public static int getIndice() {
//        return indice;
//    }

    public static void setIndice(int nuovoIndice) {
        indice = nuovoIndice;
    }

    @FXML
    private void HandlelogOut(ActionEvent event) {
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
