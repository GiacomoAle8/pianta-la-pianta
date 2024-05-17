package com.example.piantalapianta3;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.*;
import java.util.List;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javafx.scene.control.TableView;

public class GestioneGiocatoriController {
    @FXML private LeaderBoard leaderboard;

    @FXML
    private TextField codicePartitaField;

    @FXML
    private TextField usernameField;

    private static final int MAX_GIOCATORI = 3;

    public static List<Partecipante> listaGiocatoriPartita = new ArrayList<>();

    private static String codicePartitaGenerato;
    private String usernameGiocatore;

    @FXML
    Label giocatore1;
    @FXML
    Label giocatore2;
    @FXML
    Label giocatore3;
    private int prossimaLabel = 1;

    // Metodo per impostare l'istanza della tabella


   /* public void initialize() {
        listaGiocatoriPartita.clear();
        numeroGiocatori.getItems().addAll(0,1, 2, 3);
        numeroGiocatori.setValue(0); // Imposta il valore predefinito
    } //questo metodo va bene*/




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
        int lunghezzaCodice = 5;
        String caratteriPossibili = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        StringBuilder codiceCasuale = new StringBuilder();

        // Aggiungi la lettera "P" come primo carattere del codice casuale
        codiceCasuale.append("PC");

        for (int i = 0; i < lunghezzaCodice; i++) {
            int index = random.nextInt(caratteriPossibili.length());
            char carattereCasuale = caratteriPossibili.charAt(index);
            codiceCasuale.append(carattereCasuale);
        }
        return codiceCasuale.toString();
    }

    /* @FXML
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
    }*/

    private void mostraMessaggioErrore(String messaggio) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Errore");
        alert.setHeaderText(null);
        alert.setContentText(messaggio);
        alert.showAndWait();
    }


    @FXML
    private void aggiungiAllaPartita() {
        usernameGiocatore = usernameField.getText().trim();
        if (listaGiocatoriPartita.size() == MAX_GIOCATORI) {
            mostraMessaggioErrore("La partita ha già il numero massimo di giocatori");
            usernameField.clear();
        }
        // Aggiungi giocatori umani alla partita
        else if (usernameGiocatore.isEmpty()) {
            mostraMessaggioErrore("Inserire un username");
        }
        else if (usernameGiocatore.length() > 8){
            mostraMessaggioErrore("La lunghezza massima dell'username è 8 caratteri");
            usernameField.clear();
        }

        else {
            Giocatore giocatoreAggiunto = new Giocatore(usernameGiocatore);
            listaGiocatoriPartita.add(giocatoreAggiunto);
            // Aggiorna la label corrispondente alla prossima label
            switch (prossimaLabel) {
                case 1:
                    giocatore1.setText(usernameGiocatore);
                    break;
                case 2:
                    giocatore2.setText(usernameGiocatore);
                    break;
                case 3:
                    giocatore3.setText(usernameGiocatore);
                    break;
            }
            prossimaLabel++;
            usernameField.clear();
            System.out.println(giocatoreAggiunto.getUsername());
        }
    }

    @FXML
    private void aggiungiBot() {
        // Aggiungi i bot alla partita
         if(listaGiocatoriPartita.size() < MAX_GIOCATORI) {
            // Se ci sono giocatori reali, controlla se sono meno di 3 e aggiungi i bot necessari
            int numGiocatori = listaGiocatoriPartita.size();
            int numBotDaAggiungere = MAX_GIOCATORI - numGiocatori;
            for (int i = 0; i < numBotDaAggiungere; i++) {
                    String usernameBot = "Bot" + (i + 1);
                    BOT bot = new BOT(usernameBot);
                    listaGiocatoriPartita.add(bot);
                    // Aggiorna la label corrispondente alla prossima label
                    switch (prossimaLabel) {
                        case 1:
                            giocatore1.setText(usernameBot);
                            break;
                        case 2:
                            giocatore2.setText(usernameBot);
                            break;
                        case 3:
                            giocatore3.setText(usernameBot);
                            break;
                    }
                    prossimaLabel++;
                    System.out.println(usernameBot + " aggiunto");
                }
            } else mostraMessaggioErrore("La partita ha già il numero massimo di giocatori");
        }



    // Metodo per impostare il riferimento al controller della LeaderBoard

    @FXML
    public void CreaPartitaButton() {
        setLeaderboardController(this.leaderboard);
        CreaPartita(codicePartitaGenerato, listaGiocatoriPartita);


    }

    private void setLeaderboardController(LeaderBoard leaderboard) {
        this.leaderboard = leaderboard;

    }

    // Metodo per creare e salvare un file di testo con il codice della partita e l'elenco dei giocatori
    public void CreaPartita(String codicePartita, List<Partecipante> giocatori) {
            if (codicePartita != null && giocatori.size() == MAX_GIOCATORI) {
                if(!cercaCodice(codicePartita)) {
                String nomeFile = codicePartita + ".txt"; // Nome del file basato sul codice della partita

                try (BufferedWriter writer = new BufferedWriter(new FileWriter(nomeFile))) {
                    //scrittura dei dati su file
                    writer.write(codicePartita);
                    writer.newLine(); // Vai a capo dopo il codice della partita
                    for (Partecipante giocatore : giocatori) {
                        writer.write(giocatore.getUsername());
                        writer.newLine(); // Vai a capo dopo il codice della partita
                        new ModificaLeaderBoard().aggiungiGiocatoreLeaderBoard(giocatore.getUsername());
                    }


                    System.out.println("Partita salvata con successo nel file: " + nomeFile);
                    aggiungiPartitaAlFileListaPartita(codicePartita);
                    stampaContenutoFile(nomeFile);
                    stampaContenutoFile("LeaderBoardFile.csv");

                } catch (IOException e) {
                    System.err.println("Errore durante il salvataggio della partita: " + e.getMessage());
                }
            } else {
                mostraMessaggioErrore("È già esistente una partita con questo codice, genera un codice nuovo");
            }
        }
        else{ mostraMessaggioErrore("Non hai generato un codice per la partita o non hai inserito tutti i partecipanti");
        }
    }



    public static boolean cercaCodice(String codiceDaCercare) {
        //se trova il codice restituisce true, altrimenti restituisce false
        try {
            FileReader fileReader = new FileReader("LISTA DELLE PARTITE.txt");
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            String riga;

            while ((riga = bufferedReader.readLine()) != null) {
                if (riga.contains(codiceDaCercare)) {
                    bufferedReader.close();
                    return true;
                }
            }

            bufferedReader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return false;
    }





    public void stampaContenutoFile(String nomeFile) {
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeFile))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.err.println("Errore durante la lettura del file: " + e.getMessage());
        }
    }

    // Metodo per aggiungere il codice della partita al file "LISTA DELLE PARTITE.txt"
    private void aggiungiPartitaAlFileListaPartita(String codicePartita) {
        String nomeFileListaPartite = "LISTA DELLE PARTITE.txt";

        try (BufferedWriter writerListaPartite = new BufferedWriter(new FileWriter(nomeFileListaPartite, true))) {
            writerListaPartite.write(codicePartita);
            writerListaPartite.newLine(); // Vai a capo dopo il codice della partita
            System.out.println("Codice della partita aggiunto al file: " + nomeFileListaPartite);
        } catch (IOException e) {
            System.err.println("Errore durante l'aggiunta del codice della partita al file: " + e.getMessage());
        }
    }

    @FXML
    private void HandlelogOut(ActionEvent event) {

        listaGiocatoriPartita.clear();
        codicePartitaGenerato = null;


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

            listaGiocatoriPartita.clear();
            codicePartitaGenerato = null;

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
