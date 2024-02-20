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

import java.util.*;
import java.io.*;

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

    private List<String> listaGiocatoriPartita = new ArrayList<>();
    private int numeroMassimoGiocatori = 3;
    private static final String nomeFile = "giocatori.txt";

    private String codiceGenerato = GestioneGiocatoriController.getCodiceGenerato();
    private String codiceGeneratoTorneo = SchermataTorneoController.getCodiceGenerato();

    @FXML
    private void handleVerificaCodiceButtonAction(ActionEvent event) {
        String username = usernameField.getText();
        String codiceInserito = codiceField.getText();

        if (codiceInserito != null && (codiceInserito.equals(codiceGenerato) || codiceInserito.equals(codiceGeneratoTorneo))) {
            System.out.println("Codice corretto. Proseguire con la logica...");

            if (!usernameEsistente(username)) {
                aggiungiUsernameAlFile(username);
                listaGiocatoriPartita.add(username);
                System.out.println("Utente aggiunto alla lista partita: " + username);
            } else {
                incrementaPartiteGiocate(username);
                System.out.println("Utente già presente nel file. Partite giocate incrementate per: " + username);
            }
        } else {
            System.out.println("Codice errato. Verifica il codice e riprova.");
        }
    }

    private void aggiungiUsernameAlFile(String username) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeFile, true))) {
            writer.println(username + ":1"); // Numero di partite giocate inizializzato a 1
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private boolean usernameEsistente(String username) {
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith(username + ":")) {
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    private void incrementaPartiteGiocate(String username) {
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeFile));
             PrintWriter writer = new PrintWriter(new FileWriter(nomeFile + ".tmp"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                String currentUsername = parts[0];
                int partiteGiocate = Integer.parseInt(parts[1]);

                if (currentUsername.equals(username)) {
                    partiteGiocate++;
                    writer.println(username + ":" + partiteGiocate);
                } else {
                    writer.println(line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        File file = new File(nomeFile + ".tmp");
        File nuovoFile = new File(nomeFile);
        if (file.renameTo(nuovoFile)) {
            System.out.println("Partite giocate aggiornate per " + username);
        } else {
            System.out.println("Errore durante l'aggiornamento delle partite giocate per " + username);
        }
    }

    // Metodo per tornare alla pagina precedente (PrimaPagina.fxml)
    public void tornaIndietro(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("PrimaPagina.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    // Metodo per iniziare una nuova partita e passare alla schermata del campo di gioco (Campo_gioco.fxml)
    public void iniziaPartita(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("campoGioco.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

}
