package com.example.piantalapianta3;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GestioneGiocatoriController {

    @FXML
    private  TextField codicePartitaField;

    @FXML
    private ChoiceBox<Integer> numeroGiocatori;

    private static final int MAX_GIOCATORI = 3;

    public static List<Partecipante> listaGiocatoriPartita = new ArrayList<>();

    private static String codicePartitaGenerato;


    public void initialize() {
        listaGiocatoriPartita.clear();
        numeroGiocatori.getItems().addAll(0,1, 2, 3);
        numeroGiocatori.setValue(0); // Imposta il valore predefinito
    } //questo metodo va bene


    public  int getNumeroGiocatori(){
        return numeroGiocatori.getValue();
    }

    @FXML
    public void generaCodice() {
        codicePartitaGenerato = generareCodiceCasuale();
        codicePartitaField.setText(codicePartitaGenerato);
        // Stampa il valore di codicePartitaGenerato per il debug
        System.out.println("Codice partita generato: " + codicePartitaGenerato);


    }



    public static  String getCodicePartitaGenerato(){
        return codicePartitaGenerato;
    }

    public static List<Partecipante> getListaGiocatoriPartita(){
        return listaGiocatoriPartita;
    }

    public String generareCodiceCasuale() {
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

     @FXML
    private void aggiungiAllaPartita() {
        int numGiocatori = numeroGiocatori.getValue(); // Ottieni il numero di giocatori scelto dall'amministratore
        if (numGiocatori >= 0 && numGiocatori <= MAX_GIOCATORI) { // Verifica se il numero di giocatori è valido
            listaGiocatoriPartita.clear(); // Pulisci la lista dei giocatori

            // Aggiungi giocatori umani alla partita
            for (int i = 0; i < numGiocatori; i++) {
                Giocatore giocatoreAggiunto = new Giocatore();
                listaGiocatoriPartita.add(giocatoreAggiunto);
                System.out.println(giocatoreAggiunto.getUsername());
            }

            // Calcola il numero di bot da aggiungere
            int numBotDaAggiungere = MAX_GIOCATORI - numGiocatori;
            // Aggiungi bot alla partita
            for (int i = 0; i < numBotDaAggiungere; i++) {
                BOT botAggiunto = new BOT("Bot" + i);
                listaGiocatoriPartita.add(botAggiunto);
                System.out.println(botAggiunto.getUsername());
            }

            // Genera e visualizza il codice della partita
           // codicePartitaGenerato = generareCodiceCasuale();
            //codicePartitaField.setText(codicePartitaGenerato);
            //System.out.println(codicePartitaField.getText());
            //System.out.println(codicePartitaGenerato);
        } else {
            // Gestione dell'errore per numero di giocatori non valido
            System.out.println("Numero di giocatori non valido");
        }
    }

























    @FXML
    private void HandlelogOut(ActionEvent event) {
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


}
