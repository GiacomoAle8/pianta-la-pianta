package com.example.piantalapianta3;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GestioneGiocatoriController {

    @FXML
    private TextField codicePartitaField;

    private static final int MAX_GIOCATORI = 3;

    public static List<Partecipante> listaGiocatoriPartita = new ArrayList<>();

    private static String codicePartitaGenerato;
    @FXML
    private Label labelGiocatore1;
    @FXML
    private Label labelGiocatore2;
    @FXML
    private Label labelGiocatore3;
    private boolean aggiuntaGiocatoreInCorso = false; // dichiarazione del flag
    @FXML
    private TextField usernameField;
    @FXML private TextArea fileContentTextArea;

    @FXML public void inizialize(){
        fileContentTextArea = new TextArea();
    }
    @FXML
    public void generaCodice() {
        codicePartitaGenerato = generareCodiceCasuale();
        codicePartitaField.setText(codicePartitaGenerato);
        // Stampa il valore di codicePartitaGenerato per il debug
        System.out.println("Codice partita generato: " + codicePartitaGenerato);


    }


    public static String getCodicePartitaGenerato() {
        return codicePartitaGenerato;
    }

    public static List<Partecipante> getListaGiocatoriPartita() {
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

        String username = usernameField.getText().trim();
        // Verifica se il campo del nome utente non è vuoto
        if (!username.isEmpty()) {
            // aggiungi i giocatori umani alla partita
            if (listaGiocatoriPartita.size() < MAX_GIOCATORI) {
                //Crea un nuovo giocatore
                Giocatore nuovoGiocatore = new Giocatore(username);
                // Aggiungi il giocatore alla lista
                listaGiocatoriPartita.add(nuovoGiocatore);

                // Aggiorna le label dei giocatori
                updatePlayerLabels(username, listaGiocatoriPartita.size() - 1);
                // Scrivi il giocatore nel file CSV
                writePlayerToFile(nuovoGiocatore);

                // Pulisci il TextField per l'inserimento del prossimo nome utente
                usernameField.clear();

            } else {
                // Gestisci il caso in cui non ci sia spazio disponibile per ulteriori giocatori
                System.out.println("La partita è già al completo");
                String filePath = generateFilePathForPartita();
                displayFileContent(filePath);
            }
        } else {
            // Gestisci il caso in cui il campo del nome utente sia vuoto
            System.out.println("Inserisci un nome utente valido");
        }
    }

    private void writePlayerToFile(Giocatore giocatore) {
        String filePath = generateFilePathForPartita();
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath, true))) {
            // Verifica se il file è vuoto
            File file = new File(filePath);
            boolean fileEmpty = file.length() == 0;

            // Se il file è vuoto, scrivi l'intestazione delle colonne
            if (fileEmpty) {
                writer.println("Codice Partita | Giocatori            | Partite Vinte | Partite Giocate");
                writer.println("--------------------------------------------------------------------------------");
            }

            // Formatta i dati del giocatore
            String formattedData = String.format("%-15s | %-20s | %-13s | %-15s%n", getCodicePartitaGenerato(), giocatore.getUsername(), giocatore.getPartiteVinte(), giocatore.getPartiteGiocate());
            writer.write(formattedData);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    private String generateFilePathForPartita() {
        String codicePartita = getCodicePartitaGenerato(); // Genera il codice univoco per la partita
        return codicePartita + ".csv"; // Restituisce il percorso del file CSV per la partita
    }

    public void displayFileContent(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
           StringBuilder content = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
            //visualizza il contenuto nella TextArea
            fileContentTextArea.setText(content.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }

    }



    private void updatePlayerLabels(String username, int i) {
        switch (i) {
            case 0:
                labelGiocatore1.setText(username);

                break;
            case 1:
                labelGiocatore2.setText(username);
                break;
            case 2:
                labelGiocatore3.setText(username);
                break;
            default:
                //Non fare nulla se indice non è valido
                break;
    }
    }

         /*if (numGiocatori >= 0 && numGiocatori <= MAX_GIOCATORI) { // Verifica se il numero di giocatori è valido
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
                 BOT botAggiunto = new BOT();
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
         }*/






    @FXML
    private void HandlelogOut(ActionEvent event) {
        // Aggiungi bot se il numero di giocatori è inferiore a 3
        int numGiocatoriAggiunti = listaGiocatoriPartita.size();
        if (numGiocatoriAggiunti < MAX_GIOCATORI) {
            int numBotDaAggiungere = MAX_GIOCATORI - numGiocatoriAggiunti;
            for (int i = 0; i < numBotDaAggiungere; i++) {
                BOT botAggiunto = new BOT();
                listaGiocatoriPartita.add(botAggiunto);
                System.out.println(botAggiunto.getUsername());
            }
        }
        // Stampa la lista dei giocatori aggiunti
        System.out.println("Lista dei giocatori aggiunti:");
        for (Partecipante giocatore : listaGiocatoriPartita) {
            System.out.println(giocatore.getUsername());
        }


        // Implementa la logica per il logout
        Node sourceNode = (Node) event.getSource();
        Stage stage = (Stage) sourceNode.getScene().getWindow();
        String fxmlFileName = "PrimaPagina.fxml";
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlFileName));
            Scene scene = new Scene(root);
            stage.setScene(scene);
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
