package com.example.piantalapianta3;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import java.util.List;
import java.util.ArrayList;

public class ModTorneoController {

    @FXML
    private Label giocatore1Label;

    @FXML
    private Label giocatore2Label;

    @FXML
    private Label giocatore3Label;

    @FXML
    private Label giocatore4Label;

    @FXML
    private Label giocatore5Label;

    @FXML
    private Label giocatore6Label;

    @FXML
    private Label giocatore7Label;

    @FXML
    private Label giocatore8Label;

    @FXML
    private Label giocatore9Label;
    private Label labelVincitorePartita1;

    @FXML
    private Label labelVincitorePartita2;

    @FXML
    private Label labelVincitorePartita3;

    @FXML
    private Label labelVincitoreFinale;

    // Lista dei partecipanti del torneo
    private List<Partecipante> partecipanti;

    // Lista per memorizzare gli username dei vincitori delle partite
    private List<String> vincitoriPartite = new ArrayList<>();



    // Metodo per aggiungere i giocatori al layout
    public void aggiungiGiocatori(List<Partecipante> listaGiocatori) {
        // Assicurati che la lista dei giocatori non sia più lunga del numero di label disponibili
        int numGiocatori = listaGiocatori.size();
        if (numGiocatori > 9) {
            throw new IllegalArgumentException("Numero di giocatori troppo grande per il layout attuale");
        }

        // Aggiungi i giocatori ai label
        for (int i = 0; i < numGiocatori; i++) {
            Partecipante giocatore = listaGiocatori.get(i);
            String username = giocatore.getUsername();
            switch (i) {
                case 0:
                    giocatore1Label.setText(username);
                    break;
                case 1:
                    giocatore2Label.setText(username);
                    break;
                case 2:
                    giocatore3Label.setText(username);
                    break;
                case 3:
                    giocatore4Label.setText(username);
                    break;
                case 4:
                    giocatore5Label.setText(username);
                    break;
                case 5:
                    giocatore6Label.setText(username);
                    break;
                case 6:
                    giocatore7Label.setText(username);
                    break;
                case 7:
                    giocatore8Label.setText(username);
                    break;
                case 8:
                    giocatore9Label.setText(username);
                    break;
            }
        }
    }

    // Metodo per impostare il vincitore della partita
    public void setVincitorePartita(int numeroPartita, String usernameVincitore) {
        // Aggiorna l'username del vincitore nella lista dei vincitori delle partite
        vincitoriPartite.add(usernameVincitore);

        // Trova il partecipante corrispondente all'username del vincitore
        Partecipante vincitore = null;
        for (Partecipante partecipante : partecipanti) {
            if (partecipante.getUsername().equals(usernameVincitore)) {
                vincitore = partecipante;
                break;
            }
        }
        if (vincitore != null) {
            // Aggiorna il label corrispondente con l'username del vincitore
            switch (numeroPartita) {
                case 1:
                    labelVincitorePartita1.setText(vincitore.getUsername());
                    break;
                case 2:
                    labelVincitorePartita2.setText(vincitore.getUsername());
                    break;
                case 3:
                    labelVincitorePartita3.setText(vincitore.getUsername());
                    break;
                default:
                    // Gestione dell'errore nel caso in cui il numero della partita non sia valido
                    break;
            }
        }
    }
}