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
import javafx.application.Application;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.io.IOException;

public class EliminaModificaGiocatore {
    @FXML
    private TextField nomeGiocatoreTextField;
    @FXML
    private Button eliminaGiocatoreButton;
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
    boolean nomeTrovato = false;
        while (iterator.hasNext()) {
            Giocatore giocatore = iterator.next();
             if (giocatore.getUsername().equalsIgnoreCase(nomeGiocatore)) {
                 iterator.remove(); // Usa l'iteratore per rimuovere l'elemento in modo sicuro
                 mostraInfo("ELIMINAZIONE CONFERMATA", "Il giocatore è stato eliminato con successo");
                 nomeTrovato = true;
            }
        }
        if(!nomeTrovato){
            mostraAlertErrore("ERRORE!", "Non esiste un giocatore con questo username");
        }
        aggiornaLeaderBoardSuFile(giocatoriCorrenti);
    }

    public void eliminaPartita(String parolaDaRimuovere) {
        boolean partitaTrovata = false;
        List<String> righeModificate = new ArrayList<>();
        if (!partitaDaEliminare.getText().startsWith("PT")) {
            // Leggi il file e modifica le righe
            try (BufferedReader reader = new BufferedReader(new FileReader("LISTA DELLE PARTITE.txt"))) {
                String riga;
                while ((riga = reader.readLine()) != null) {
                    if (!riga.contains(parolaDaRimuovere)) {
                        righeModificate.add(riga);
                    }
                    else{
                        eliminaFile(parolaDaRimuovere + ".txt");
                        partitaTrovata = true;

                    }
                }
                reader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }

            if(partitaTrovata) {
                // Scrive il file con le righe modificate
                try (BufferedWriter writer = new BufferedWriter(new FileWriter("LISTA DELLE PARTITE.txt"))) {
                    for (String riga : righeModificate) {
                        writer.write(riga);
                        writer.newLine();
                    }
                    writer.close();
                    mostraInfo("ELIMINAZIONE CONFERMATA", "La partita è stata eliminata con successo");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            else mostraAlertErrore("ERRORE", "Non esiste una partita con questo codice.");
        }
        else {
            mostraAlertErrore("ERRORE","Non puoi eliminare una partita appartenente a un torneo. Per farlo dovrai eliminare direttamente il torneo.");
        }

    }

    private void eliminaFile(String nomeFile){
        Path path = Paths.get(nomeFile);
        try{
            Files.delete(path);
            System.out.println("File partita eliminato con successo");
        }
        catch(IOException e){
            System.out.println("Errore nell'eliminazione del file" + e.getMessage());
        }
    }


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

        Stage stageAttuale = (Stage) ((Node) event.getSource()).getScene().getWindow();

        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("SceltaModalitaPartite.fxml"));
            Parent root = loader.load();


            Scene scene = new Scene(root);

            Stage stagePrecedente = new Stage();
            stagePrecedente.setScene(scene);

            stageAttuale.close();

            stagePrecedente.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void mostraInfo(String titolo, String messaggio) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(titolo);
        alert.setHeaderText(null);
        alert.setContentText(messaggio);
        alert.showAndWait();
    }

    private void mostraAlertErrore(String titolo, String messaggio) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titolo);
        alert.setHeaderText(null);
        alert.setContentText(messaggio);
        alert.showAndWait();
    }

}

