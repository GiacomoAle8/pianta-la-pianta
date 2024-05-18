package com.example.piantalapianta3;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class EliminaModificaGiocatore {
    @FXML
    private TextField nomeGiocatoreTextField;
    @FXML
    private TextField nuovoNomeGiocatoreTextField;
    @FXML
    private Button eliminaGiocatoreButton;
    @FXML
    private Button aggiornaNome;
    @FXML
    private Button cambiaScenaButton;
    @FXML
    private TextField partitaDaEliminare;


    @FXML
    public void eliminaGiocatoreButtonClicked() {
        // Ottenere il nome del giocatore dal campo di testo
        String nomeGiocatore = nomeGiocatoreTextField.getText();

        // Chiamare il metodo eliminaGiocatore() passando il nome del giocatore
        eliminaGiocatore(nomeGiocatore);
    }

    @FXML
    public void eliminaPartitaButtonClicked() {
        // Ottenere il nome del giocatore dal campo di testo
        String partitaEliminata = partitaDaEliminare.getText();

        // Chiamare il metodo eliminaGiocatore() passando il nome del giocatore
        eliminaPartita(partitaEliminata);
    }


    ModificaLeaderBoard modificaLeaderBoard = new ModificaLeaderBoard();
    List<Giocatore> giocatoriCorrenti = modificaLeaderBoard.caricaLeaderBoardDaFile();

    // Metodo per eliminare un giocatore dalla leaderboa
    public void eliminaGiocatore(String nomeGiocatore) {
        Iterator<Giocatore> iterator = giocatoriCorrenti.iterator();
        while (iterator.hasNext()) {
            Giocatore giocatore = iterator.next();
            if (giocatore.getUsername().equals(nomeGiocatore)) {
                iterator.remove(); // Usa l'iteratore per rimuovere l'elemento in modo sicuro
            }
        }
        aggiornaLeaderBoardSuFile(giocatoriCorrenti);
    }

    public void eliminaPartita( String parolaDaRimuovere) {
        List<String> righeModificate = new ArrayList<>();

        // Leggi il file e modifica le righe
        try (BufferedReader reader = new BufferedReader(new FileReader("LISTA DELLE PARTITE.txt"))) {
            String riga;
            while ((riga = reader.readLine()) != null) {
                if (!riga.contains(parolaDaRimuovere)) {
                    righeModificate.add(riga);
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Scrivi il file con le righe modificate
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("LISTA DELLE PARTITE.txt"))) {
            for (String riga : righeModificate) {
                writer.write(riga);
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }




//    // Metodo per modificare il nome di un giocatore nella leaderboard
//    @FXML public void aggiornaNomeButtonClicked(){
//        String nomeGiocatore = nomeGiocatoreTextField.getText();
//        System.out.println(nomeGiocatore);
//        String nuovoNomeGiocatore = nuovoNomeGiocatoreTextField.getText();
//        System.out.println(nuovoNomeGiocatore);
//        modificaNomeGiocatore(nomeGiocatore,nuovoNomeGiocatore);
//    }


//    @FXML public void modificaNomeGiocatore(String vecchioNome, String nuovoNome) {
//        ModificaLeaderBoard modificaLeaderBoard = new ModificaLeaderBoard();
//        List<Giocatore> giocatoriCorrenti = modificaLeaderBoard.caricaLeaderBoardDaFile();
//        Iterator<Giocatore> iterator = giocatoriCorrenti.iterator();
//        while (iterator.hasNext()) {
//            Giocatore giocatore = iterator.next();
//            if (giocatore.getUsername().equals(vecchioNome)) {
//                giocatore.setUsername(nuovoNome);
//                System.out.println(giocatore.getUsername());
//            }
//        }
//        aggiornaLeaderBoardSuFile( giocatoriCorrenti.iterator());
//        LeaderBoard leaderBoard = new LeaderBoard();
//        //leaderBoard.refreshTableView(giocatoriCorrenti);
//
//
//        // modificaLeaderBoard.caricaLeaderBoardDaFile();
//    }

    // Metodo per caricare i dati della leaderboard da file


    // Metodo per aggiornare i dati della leaderboard su file
    @FXML private void aggiornaLeaderBoardSuFile(List<Giocatore> giocatori) {

        try (FileWriter writer = new FileWriter("LeaderBoardFile.csv",false)) {
             for (Giocatore giocatore : giocatori){
                 writer.write(giocatore.toCSVFormat() + "\n");
            }
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    public void cambiaScena(ActionEvent event) {
        try {
            // Carica il file FXML della nuova schermata
            FXMLLoader loader = new FXMLLoader(getClass().getResource("LeaderBoard.fxml"));
            Parent root = loader.load();

            // Ottieni il riferimento alla scena attuale
            Scene scene = new Scene(root);

            // Ottieni il riferimento al palco attuale
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            // Imposta la nuova scena sul palco e mostra la nuova scena
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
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

