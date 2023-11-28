package com.example.piantalapianta3;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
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
    private String nomeFile;  // Nome del file per salvare gli username

    @FXML
    private void handleVerificaCodiceButtonAction() {
        // Genera un nome univoco per il file basato sulla data/ora corrente
        String timeStamp = String.valueOf(System.currentTimeMillis());
        nomeFile = "giocatori_" + timeStamp + ".txt";

        String username = usernameField.getText();
        String codiceInserito = codiceField.getText();

        // Verifica se l'utente esiste nella lista e il codice è corretto
        if (sharedData.getCodiceGenerato().equals(codiceInserito)) {
            if (listaGiocatoriPartita.size() < numeroMassimoGiocatori) {
                if (!listaGiocatoriPartita.contains(username)) {
                    if (!usernameInUtilizzo(username)) {
                        listaGiocatoriPartita.add(username);
                        System.out.println("Utente aggiunto alla lista partita: " + username);
                        // Salva il nome del file corrente in cui verranno scritti gli username
                        salvaNomeFileCorrente();
                    } else {
                        System.out.println("L'username è già in utilizzo. Scegli un altro nome.");
                    }
                } else {
                    System.out.println("L'username è già presente nella lista partita.");
                }
            } else {
                System.out.println("Hai raggiunto il numero massimo di giocatori consentiti.");
            }
        } else {
            System.out.println("Accesso negato. Verifica l'username e il codice.");
        }
        // Non pulisce il campo username dopo la verifica
    }

    @FXML
    private void handleFineButtonAction() {
        // Logica per salvare o elaborare la lista degli utenti della partita
        System.out.println("Lista utenti partita: " + listaGiocatoriPartita);

        // Chiudi la finestra corrente
        fineButton.getScene().getWindow().hide();
    }

    @FXML
    private void handleSettareUtentiButtonAction() {
        // Aggiunge l'username al file e associa all'utente della partita
        String username = usernameField.getText();
        if (!username.isEmpty()) {
            // Aggiungi l'username al file
            aggiungiUsernameAlFile(username);
            // Aggiungi l'username alla lista dei giocatori della partita
            listaGiocatoriPartita.add(username);
            System.out.println("Utente aggiunto alla lista partita: " + username);
            // Non pulisce il campo username dopo la verifica
        }
    }

    private void aggiungiUsernameAlFile(String username) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nomeFile, true))) {
            // Aggiungi l'username al file
            writer.write(username);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void salvaNomeFileCorrente() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("nomeFileCorrente.txt"))) {
            writer.write(nomeFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private boolean usernameInUtilizzo(String username) {
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.equals(username)) {
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }
}
