package com.example.piantalapianta3;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class AccessoGiocatoriController {

    @FXML
    private TextField usernameField;

    @FXML
    private TextField codiceField;

    @FXML
    private Button aggiungiGiocatoreButton;

    private Map<String, Giocatore> giocatori;

    public AccessoGiocatoriController() {
        giocatori = new HashMap<>();
        caricaGiocatoriDaFile();
    }

    @FXML
    private void handleVerificaCodiceButtonAction() {
        // Implementa la logica per verificare il codice (se necessario)
    }

    @FXML
    private void handleAggiungiGiocatoreButtonAction() {
        String username = usernameField.getText();
        String codice = codiceField.getText();

        // Verifica se l'username è già presente
        if (giocatori.containsKey(username)) {
            // Modifica i dati del giocatore esistente
            Giocatore giocatore = giocatori.get(username);
            aggiornaDatiGiocatore(giocatore);
        } else {
            // Crea un nuovo giocatore
            Giocatore nuovoGiocatore = new Giocatore(username);
            giocatori.put(username, nuovoGiocatore);
        }

        // Aggiungi i dati al file
        salvaGiocatoriSuFile();

        // Puoi implementare ulteriore logica qui
    }

    private void aggiornaDatiGiocatore(Giocatore giocatore) {
        // Implementa la logica per l'aggiornamento dei dati del giocatore
        giocatore.incrementaPartiteGiocate();
        // Aggiungi ulteriori logiche per aggiornare altri dati del giocatore
    }

    private void caricaGiocatoriDaFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("giocatori.dat"))) {
            giocatori = (Map<String, Giocatore>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("File dei giocatori non trovato. Verrà creato un nuovo file.");
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void salvaGiocatoriSuFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("giocatori.dat"))) {
            oos.writeObject(giocatori);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
