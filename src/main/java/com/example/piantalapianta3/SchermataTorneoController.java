package com.example.piantalapianta3;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SchermataTorneoController {
    @FXML
    private TextField codicePartitaField;
    private String usernameGiocatore;
    @FXML
    private TextField usernameField;
    private String codiceTorneo;
    private static List<Partecipante> giocatoriTorneo = new ArrayList<>();
    private final int NUMERO_GIOCATORI_MAX = 9;

    // Metodo per generare il codice casuale del torneo
    private String generareCodiceCasuale() {
        int lunghezzaCodice = 6;
        String caratteriPossibili = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        StringBuilder codiceCasuale = new StringBuilder();

        // Aggiungi la lettera "T" come primo carattere del codice casuale
        codiceCasuale.append('T');

        for (int i = 0; i < lunghezzaCodice; i++) {
            int index = random.nextInt(caratteriPossibili.length());
            char carattereCasuale = caratteriPossibili.charAt(index);
            codiceCasuale.append(carattereCasuale);
        }
        return codiceCasuale.toString();
    }

    private String generareCodiceCasualePartita() {
        int lunghezzaCodice = 5;
        String caratteriPossibili = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        StringBuilder codiceCasuale = new StringBuilder();

        // Aggiungi la lettera "P" come primo carattere del codice casuale
        codiceCasuale.append("PT");

        for (int i = 0; i < lunghezzaCodice; i++) {
            int index = random.nextInt(caratteriPossibili.length());
            char carattereCasuale = caratteriPossibili.charAt(index);
            codiceCasuale.append(carattereCasuale);
        }
        System.out.println(codiceCasuale.toString());
        return codiceCasuale.toString();
    }

    // Metodo chiamato quando si genera il codice del torneo
    @FXML
    private void generaCodice() {
        codiceTorneo = generareCodiceCasuale();
        codicePartitaField.setText(codiceTorneo);
    }

    // Metodo chiamato quando si aggiunge un giocatore al torneo
    @FXML
    private void aggiungiGiocatore() {
        usernameGiocatore = usernameField.getText().trim();
        if (giocatoriTorneo.size() == NUMERO_GIOCATORI_MAX) {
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
        else if (usernameGiocatore.length() < 3){
            mostraMessaggioErrore("La lunghezza minima dell'username è di 3 caratteri");
            usernameField.clear();
        }
        else if (usernameGiocatore.substring(0,3).equalsIgnoreCase("bot")){
            mostraMessaggioErrore("L'username non puo' iniziare con 'bot'");
            usernameField.clear();
        }


        else {
            boolean contains = false;
            for (Partecipante partecipante : giocatoriTorneo) {
                if (partecipante.getUsername().equals(usernameField.getText())) {
                    contains = true;
                    break;
                }
            }

            if (contains) {
                mostraMessaggioErrore("L'username scelto è già in utilizzo");
            }
            else{
                Giocatore giocatoreAggiunto = new Giocatore(usernameGiocatore);
                giocatoriTorneo.add(giocatoreAggiunto);
                usernameField.clear();
                System.out.println(giocatoreAggiunto.getUsername());
            }

        }
    }

    // Metodo chiamato quando si fa il logout
    @FXML
    private void logOut(ActionEvent event) {
        giocatoriTorneo.clear();
        codiceTorneo = null;
        // Implementa la logica per il logout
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
        } catch (IOException e) {
            e.printStackTrace();
            // Gestisci eventuali eccezioni durante il caricamento del nuovo file FXML
        }


        // Crea una nuova scena con il nuovo layout e la imposta sulla finestra principale
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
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
    @FXML
    private void aggiungiBot() {
        // Aggiungi i bot alla partita
        if(giocatoriTorneo.size() < NUMERO_GIOCATORI_MAX) {
            // Se ci sono giocatori reali, controlla se sono meno di 3 e aggiungi i bot necessari
            int numGiocatori = giocatoriTorneo.size();
            int numBotDaAggiungere = NUMERO_GIOCATORI_MAX - numGiocatori;
            for (int i = 0; i < numBotDaAggiungere; i++) {
                String usernameBot = "Bot" + (i + 1);
                BOT bot = new BOT(usernameBot);
                giocatoriTorneo.add(bot);
                System.out.println(usernameBot + " aggiunto");
            }
        } else mostraMessaggioErrore("La partita ha già il numero massimo di giocatori");
    }

    private void aggiungiTorneoAlFileListaPartita(String codicePartita) {
        String nomeFileListaPartite = "LISTA DELLE PARTITE.txt";

        try (BufferedWriter writerListaPartite = new BufferedWriter(new FileWriter(nomeFileListaPartite, true))) {

            writerListaPartite.write(codicePartita);
            writerListaPartite.newLine(); // Vai a capo dopo il codice della partita

            System.out.println("Codice della partita aggiunto al file: " + nomeFileListaPartite);
        } catch (IOException e) {
            System.err.println("Errore durante l'aggiunta del codice della partita al file: " + e.getMessage());
        }
    }

    //metodo per tornare indietro
    public void handleBtnIndietro(ActionEvent event) {
        giocatoriTorneo.clear();
        codiceTorneo = null;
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

    // Metodo per mostrare un messaggio di errore
    private void mostraMessaggioErrore(String messaggio) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Errore");
        alert.setHeaderText(null);
        alert.setContentText(messaggio);
        alert.showAndWait();
    }

    // Metodo per mostrare un messaggio di conferma
    private void mostraMessaggioConferma(String messaggio) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Conferma");
        alert.setHeaderText(null);
        alert.setContentText(messaggio);
        alert.showAndWait();
    }

    @FXML
    public void CreaTorneoButton() {
        //   setLeaderboardController(this.leaderboard);
        CreaTorneo1(codiceTorneo, giocatoriTorneo);
    }

    // Metodo per creare e salvare un file di testo con il codice della partita e l'elenco dei giocatori
    public void CreaTorneo1(String codicePartita, List<Partecipante> giocatori) {
        if (codicePartita != null && giocatori.size() == 9) {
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
                    for(int i = 0; i<4; i++){
                        writer.write(generareCodiceCasualePartita());
                        writer.newLine();
                        System.out.println(generareCodiceCasualePartita());
                    }
                    System.out.println("Partita salvata con successo nel file: " + nomeFile);
                    aggiungiTorneoAlFileListaPartita(codicePartita);
                    stampaContenutoFile(nomeFile);
                    stampaContenutoFile("LeaderBoardFile.csv");

                } catch (IOException e) {
                    System.err.println("Errore durante il salvataggio della partita: " + e.getMessage());
                }
            } else {
                mostraMessaggioErrore("È già esistente un torneo con questo codice, genera un codice nuovo");
            }
        }
        else{ mostraMessaggioErrore("Non hai generato un codice per il torneo o non hai inserito tutti i partecipanti");
        }
    }
}