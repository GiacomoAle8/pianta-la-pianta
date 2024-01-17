




        package com.example.piantalapianta3;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.ArrayList;
import java.util.List;

public class CampoGiocoController {

    @FXML
    private Button buttonInizia;

    @FXML
    private Button buttonPesca;

    private Mazzo mazzo;
    private List<Giocatore> giocatori;
    private int giocatoreCorrente; // Indice del giocatore attivo
    private List<Carta> carteScartate;

public CampoGiocoController() {
    // Inizializza il mazzo
    this.mazzo = new Mazzo();

    // Inizializza la lista dei giocatori
    this.giocatori = new ArrayList<>();

    // Inizializza il giocatore corrente
    this.giocatoreCorrente = 0;

    // Inizializza la lista delle carte scartate
    this.carteScartate = new ArrayList<>();

}



    @FXML
    private void handleButtonInizia(ActionEvent event) {
        // Mescola il mazzo
        mazzo.mescolaMazzo();

        // Distribuisci le carte ai giocatori
        for (Giocatore giocatore : giocatori) {
            for (int i = 0; i < 5; i++) { // Distribuisci 5 carte a ciascun giocatore (modifica se necessario)
                Carta carta = mazzo.pesca();
                if (carta != null) {
                    giocatore.aggiungiCartaInMano(carta);
                }
            }
        }

        // Inizia con il primo giocatore
        giocatoreCorrente = 0;

        // Puoi aggiungere logiche aggiuntive qui, se necessario

        // Avviso di inizio partita
        showAlert("Inizio partita", "La partita è iniziata!");
    }


    @FXML
    private void handleButtonPesca(ActionEvent event) {
        // Verifica se è il turno del giocatore corrente
        Giocatore giocatoreAttuale = giocatori.get(giocatoreCorrente);

        // Pesca una carta dal mazzo
        Carta cartaPescata = mazzo.pesca();

        if (cartaPescata != null) {
            // Chiedi al giocatore se vuole giocare o scartare la carta
            showAlert("Pesca", "Il giocatore " + giocatoreAttuale.getUsername() +
                    " ha pescato la carta " + cartaPescata.getTipo() + ".");

            // Implementa la logica per permettere al giocatore di giocare o scartare la carta
            // Aggiungi la carta alla lista delle carte scartate se viene scartata

            // Avanza al turno successivo
            avanzareTurno();
        } else {
            showAlert("Mazzo vuoto", "Il mazzo è vuoto. La partita è finita!");
        }
    }

    private void avanzareTurno() {
        // Avanza al turno del giocatore successivo
        giocatoreCorrente = (giocatoreCorrente + 1) % giocatori.size();

        // Puoi aggiungere ulteriori logiche qui, se necessario

        // Avviso del turno successivo
        showAlert("Turno successivo", "E' il turno del giocatore " + giocatori.get(giocatoreCorrente).getUsername() + ".");
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}