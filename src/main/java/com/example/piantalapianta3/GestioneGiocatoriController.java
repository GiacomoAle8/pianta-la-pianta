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
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.ResourceBundle;

public class GestioneGiocatoriController implements Initializable {

    @FXML
    private TextField codicePartitaField;

    @FXML
    private ChoiceBox<Integer> numeroGiocatori;

    @FXML
    private Label labelMaxGiocatori;

    private static String codicePartitaGenerato;
    private List<String> listaGiocatoriPartita = new ArrayList<>();

    // Utilizziamo un Singleton per condividere il codice
    private SharedData sharedData = SharedData.getInstance();

    public static final int MAX_GIOCATORI = 3;

    public static final int maxTorneoGiocatori = 9;



    public void initialize(URL arg0, ResourceBundle arg1) {
        numeroGiocatori.getItems().addAll(1, 2, 3);
        numeroGiocatori.setValue(1); // Imposta il valore predefinito
        // Assicura che il file dei giocatori venga creato all'avvio dell'applicazione
        //FileGiocatori.creaFile();  //serve solo se utilizzo la classe FileGiocatori
    }
    public GestioneGiocatoriController() {
        this.listaGiocatoriPartita = new ArrayList<>();
    }

    @FXML
    private void generaCodice() {
        // Logica per generare un codice casuale solo se non è già stato generato
        codicePartitaGenerato = generareCodiceCasuale();
        // Imposta il codice generato nella SharedData
        sharedData.setCodiceGenerato(codicePartitaGenerato);
        // Imposta il codice generato nel TextField
        codicePartitaField.setText(codicePartitaGenerato);
    }
    private String generareCodiceCasuale() {
        // Implementazione del generatore di codici casuale
        int lunghezzaCodice = 6;
        String caratteriPossibili = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        StringBuilder codiceCasuale = new StringBuilder();
        for (int i = 0; i < lunghezzaCodice; i++) {
            int index = random.nextInt(caratteriPossibili.length());
            char carattereCasuale = caratteriPossibili.charAt(index);
            codiceCasuale.append(carattereCasuale);
        }
        return codiceCasuale.toString();
    }

    public void handleBtnIndietro(ActionEvent event) {
        // Recupera la finestra attuale
        Stage stageAttuale = (Stage) ((Node) event.getSource()).getScene().getWindow();

        try {
            // Carica la schermata precedente
            FXMLLoader loader = new FXMLLoader(getClass().getResource("SceltaModalitaPartite.fxml"));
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


    public static String getCodiceGenerato() {
        return codicePartitaGenerato;
    }

   @FXML
    private void aggiungiAllaPartita() {
        int numGiocatori = numeroGiocatori.getValue();

        if (numGiocatori <= 0 || numGiocatori > MAX_GIOCATORI) {
            System.out.println("Seleziona un numero valido di giocatori (da 1 a 3).");
            return;
        }

        // Calcola quanti posti sono disponibili per giocatori umani
        int postiDisponibili = MAX_GIOCATORI - listaGiocatoriPartita.size();

        if (numGiocatori > postiDisponibili) {
            System.out.println("Hai già aggiunto il numero massimo di giocatori per questa partita.");
            return;
        }

        // Aggiungi giocatori umani
        for (int i = 0; i < numGiocatori; i++) {
            String username = "Giocatore" + (listaGiocatoriPartita.size() + 1);  // Username sequenziale
            listaGiocatoriPartita.add(username);
            System.out.println("Giocatore aggiunto: " + username);
        }

        // Se ci sono ancora posti disponibili e il numero selezionato è maggiore del numero di giocatori umani,
        // aggiungi i bot fino al numero desiderato
        int numBotDaAggiungere = MAX_GIOCATORI - listaGiocatoriPartita.size();
        for (int i = 0; i < numBotDaAggiungere; i++) {
            String username = "Bot" + (listaGiocatoriPartita.size() + 1);  // Username sequenziale per i bot
            listaGiocatoriPartita.add(username);
            System.out.println("Bot aggiunto: " + username);
        }

        codicePartitaField.clear();
    }

    @FXML
    private void logOut(ActionEvent event) {
        // Implementa la logica per il logout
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
        } catch (IOException e) {
            e.printStackTrace();
            // Gestisci eventuali eccezioni durante il caricamento del nuovo file FXML
        }


        // Crea una nuova scena con il nuovo layout e la imposta sulla finestra principale
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void setMaxGiocatori(int maxGiocatori) {
        maxGiocatori = maxGiocatori;
        labelMaxGiocatori.setText("Max Giocatori: " + maxGiocatori);
    }
}