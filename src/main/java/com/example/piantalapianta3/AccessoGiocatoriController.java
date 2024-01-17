package com.example.piantalapianta3;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class AccessoGiocatoriController {

    @FXML
    private TextField usernameField;

    @FXML
    private TextField codiceField;

    @FXML
    private Button verificaCodiceButton;

    @FXML
    private Button fineButton;

    @FXML
    private Button settareUtentiButton;

    private SharedData sharedData = SharedData.getInstance();
    private List<String> listaGiocatoriPartita = new ArrayList<>();
    private int numeroMassimoGiocatori = 3;
    private static final String nomeFile = "giocatori.txt";// Nome del file per salvare gli username


    // Assumendo che tu abbia un'istanza di GestioneGiocatoriController chiamata gestioneGiocatoriController
    private String codiceGenerato = GestioneGiocatoriController.getCodiceGenerato();
    private String codiceGeneratoTorneo = SchermataTorneoController.getCodiceGenerato();





    private static void aggiungiUsernameAlFile(String username) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeFile, true))) {
            // Aggiungi l'username al file
            writer.println(username);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static boolean usernameEsistente(String username) {
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.equals(username)) {
                    return true; // Restituisce true se l'username è già presente nel file
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    @FXML
    private void handleVerificaCodiceButtonAction(ActionEvent event) {
        String username = usernameField.getText();
        String codiceInserito = codiceField.getText();

        // Assicurati di avere una referenza al controller GestioneGiocatoriController
        if (codiceInserito != null) {
            // Ottieni il codice generato dalla classe GestioneGiocatoriController


            // Verifica se il codice inserito è corretto
            if (codiceInserito.equals(codiceGenerato)|| codiceInserito.equals(codiceGeneratoTorneo)) {
                // Verifica ulteriori condizioni o esegui altre azioni
                System.out.println("Codice corretto. Proseguire con la logica...");
            } else {
                System.out.println("Codice errato. Verifica il codice e riprova.");
            }
        }
        if (listaGiocatoriPartita.size() < numeroMassimoGiocatori) {
            // Verifica se l'username è già presente nella lista dei giocatori della partita
            if (!listaGiocatoriPartita.contains(username)) {
                // Verifica se l'username è già presente nel file giocatori.txt
                if (!usernameEsistente(username)) {
                    // Aggiungi l'username al file e alla lista dei giocatori della partita
                    aggiungiUsernameAlFile(username);
                    listaGiocatoriPartita.add(username);
                    System.out.println("Utente aggiunto alla lista partita: " + username);
                } else {
                    System.out.println("L'username è già in utilizzo. Scegli un altro nome.");
                }
            } else {
                System.out.println("L'username è già presente nella lista partita.");
            }
        } else {
            System.out.println("Hai raggiunto il numero massimo di giocatori consentiti.");
        }

    }

    @FXML
    private void visualizzaContenutoFile(ActionEvent event) {

        try (BufferedReader reader = new BufferedReader(new FileReader(nomeFile))) {
            String line;
            System.out.println("Contenuto del file " + nomeFile + ":");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
            // Gestisci eventuali eccezioni durante la lettura del file
        }
    }

    @FXML
    private void iniziaPartita(ActionEvent event) {
        try {
            // Carica il file FXML della nuova scena (NuovoFile.fxml)
            FXMLLoader loader = new FXMLLoader(getClass().getResource("campoGioco.fxml"));
            Parent root = loader.load();

            // Ottieni il riferimento al controller della nuova scena, se necessario
            // Puoi accedervi tramite il loader, ad esempio: NuovoController nuovoController = loader.getController();

            // Crea una nuova scena con il nuovo layout e la imposta sulla finestra principale
            Scene nuovaScena = new Scene(root);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(nuovaScena);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            // Gestisci eventuali eccezioni durante il caricamento del nuovo file FXML
        }
    }

    @FXML
    private void TornaIndietro(ActionEvent event) {
        try {
            // Carica il file FXML della nuova scena (NuovoFile.fxml)
            FXMLLoader loader = new FXMLLoader(getClass().getResource("PrimaPagina.fxml"));
            Parent root = loader.load();

            // Ottieni il riferimento al controller della nuova scena, se necessario
            // Puoi accedervi tramite il loader, ad esempio: NuovoController nuovoController = loader.getController();

            // Crea una nuova scena con il nuovo layout e la imposta sulla finestra principale
            Scene nuovaScena = new Scene(root);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(nuovaScena);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            // Gestisci eventuali eccezioni durante il caricamento del nuovo file FXML
        }
    }







}
