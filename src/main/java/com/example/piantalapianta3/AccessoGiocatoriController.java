package com.example.piantalapianta3;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.util.Optional;

public class AccessoGiocatoriController {
    private static final String FILE_GIOCATORI = "giocatori.txt"; //Leaderboard
    @FXML
    private TextField usernameField;

    @FXML
    private TextField codiceField;

    private Button tornaIndietro;
    @FXML
    private Label errorLabel;

    @FXML
    private Button enterButton1;

    @FXML
    private Button AggiuntaGiocatori;

    @FXML
    private Button iniziaPartita;

    private List<Partecipante> listaGiocatoriPartita;
    private int numGiocatoriUmani;


    private GestioneGiocatoriController gestioneGiocatoriController;

    private int giocatoriUmaniLoggati = 0;

    private String codicePartitaGenerato = "";


    public void initialize() {
        // Creare un'istanza di GestioneGiocatoriController
        gestioneGiocatoriController = new GestioneGiocatoriController();
        // Ottenere la lista dei giocatori dalla classe GestioneGiocatoriController
        listaGiocatoriPartita = gestioneGiocatoriController.getListaGiocatoriPartita();
        // codicePartitaGenerato = gestioneGiocatoriController.getCodicePartitaGenerato();
        codicePartitaGenerato = gestioneGiocatoriController.getCodicePartitaGenerato();
        System.out.println(codicePartitaGenerato);
        // Contare il numero di giocatori umani
        numGiocatoriUmani = calcolaNumeroGiocatoriUmani(listaGiocatoriPartita);
    }


    private int calcolaNumeroGiocatoriUmani(List<Partecipante> giocatori) {
        int count = 0;
        for (Partecipante partecipante : giocatori) {
            if (partecipante instanceof Giocatore) {
                count++;
            }
        }
        return count;
    }

    private void stampaListaGiocatori() {
        System.out.println("Lista dei giocatori:");
        for (Partecipante giocatore : listaGiocatoriPartita) {
            System.out.println(giocatore.getUsername());
        }
    }





   /* @FXML
    private void aggiungiGiocatori(ActionEvent event) {
        stampaListaGiocatori();

        // System.out.println(codice);
        System.out.println(codicePartitaGenerato);
         AggiuntaGiocatori.setDisable(true);
        for (Partecipante giocatore : listaGiocatoriPartita) {
            //Verifico se il giocatore è un'istanza di Giocatore e quindi un giocatore umano
            if (giocatore instanceof Giocatore) {
                String codice = codiceField.getText();
                codicePartitaGenerato = gestioneGiocatoriController.getCodicePartitaGenerato();
                // Controllo se il codice inserito è corretto
                if (!codice.equals(codicePartitaGenerato)) {
                    mostraAlertErrore("Codice errato", "Inserisci un codice valido.");
                    return;
                }
                String username = usernameField.getText(); //ottengo username inserito
                //Controllo se username è vuoto
                if (username.isEmpty()) {

                    mostraAlertErrore("Username vuoto", "Inserisci un username.");
                }

                    // Aggiorno l'username del giocatore
                    ((Giocatore) giocatore).setUsername(username);
                    System.out.println(giocatore.getUsername());
                    // Incremento il contatore dei giocatori umani loggati
                    giocatoriUmaniLoggati++;
                // Pulisci i campi di input
                codiceField.clear();
                usernameField.clear();
                // Abilita nuovamente il pulsante "Aggiungi Giocatori"
                AggiuntaGiocatori.setDisable(false);


            }
        }


        // Controllo se il numero di giocatori umani loggati è maggiore del massimo
        if (giocatoriUmaniLoggati > numGiocatoriUmani) {
            mostraAlertErrore("Massimo numero di giocatori raggiunto", "Hai raggiunto il massimo numero di giocatori consentiti.");
            return;
        }

        // Controllo se tutti i giocatori umani hanno effettuato il login
        if (giocatoriUmaniLoggati == numGiocatoriUmani) {
           // iniziaPartita.setDisable(false); // Abilita il pulsante per iniziare la partita
            AggiuntaGiocatori.setDisable(true); // Disabilita il pulsante per aggiungere giocatori
            mostraAlertInfo("Tutti i giocatori umani sono entrati", "Puoi iniziare la partita.");
        }

        // Stampare la lista dei giocatori aggiornata
        stampaListaGiocatori();
    }









    private void mostraAlertInfo(String titolo, String messaggio) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titolo);
        alert.setHeaderText(null);
        alert.setContentText(messaggio);
        alert.showAndWait();
    }


*/

















   /* private void aggiungiGiocatori() {// Verifica il codice della partita solo una volta
        if (codiceField.getText().equals(codiceGenerato)) {
            System.out.println("Codice partita corretto");

            // Itera su tutti i giocatori nella lista
            for (Giocatore giocatore : getListaGiocatori()) {
                // Verifica se il giocatore è un'istanza di Giocatore
                if (giocatore instanceof Giocatore) {
                    // Imposta il nome utente per il giocatore corrente
                    giocatore.setUsername(usernameField.getText());

                    // Controlla se username è già presente nel file
                    try {
                        if (controllaStringaPresente(usernameField.getText(), FILE_GIOCATORI)) {
                        System.out.println("La stringa è presente nel file.");
                        } else {
                            System.out.println("La stringa non è presente nel file.");
                            try (BufferedWriter writer = new BufferedWriter(new FileWriter("giocatori.txt", true))) {
                                writer.write(usernameField.getText());
                                writer.newLine(); // Aggiunge una nuova riga dopo la stringa
                                System.out.println("Stringa aggiunta con successo al file.");
                            } catch (IOException e) {
                                System.err.println("Si è verificato un errore durante l'aggiunta della stringa al file: " + e.getMessage());
                            }
                        }
                    } catch (IOException e) {
                        System.err.println("Errore durante la lettura del file: " + e.getMessage());
                    }
                }
            }
        } else {
            System.out.println("Codice errato");
        }
    }*/


    public static boolean controllaStringaPresente(String stringaDaCercare, String nomeFile) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeFile))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                if (linea.contains(stringaDaCercare)) {
                    return true;
                }
            }
        }
        return false;
    }




   /* private void caricaGiocatori() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_GIOCATORI))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length >= 2) { // Assicura che la riga abbia almeno due parti separate da ":"
                    String username = parts[0];
                    String[] statistiche = parts[1].split(",");
                    if (statistiche.length >= 2) { // Assicura che ci siano almeno due elementi nelle statistiche
                        int partiteGiocate = Integer.parseInt(statistiche[0]);
                        int partiteVinte = Integer.parseInt(statistiche[1]);
                        // int partitePerse = Integer.parseInt(statistiche[2]);
                        Giocatore giocatore = new Giocatore(username);
                        Giocatori.add(giocatore);
                    } else {
                        System.err.println("Formato delle statistiche non valido nella riga: " + line);
                    }
                } else {
                    System.err.println("Formato della riga non valido: " + line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            mostraAlertErrore("Errore di caricamento", "Si è verificato un errore durante il caricamento dei dati dei giocatori.");
        }
    }*/


 /*   private void salvaGiocatori() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_GIOCATORI))) {
            for (Giocatore giocatore : Giocatori) {
                String line = giocatore.getUsername() + ":" + giocatore.getPartiteGiocate() + "," + giocatore.getPartiteVinte(); //+ giocatore.getPartitePerse();
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
            mostraAlertErrore("Errore di salvataggio", "Si è verificato un errore durante il salvataggio dei dati dei giocatori.");
        }
    }*/


    @FXML
    public void tornaIndietro(ActionEvent event) {
        try {
            // Carica la vista precedente da un file FXML
            FXMLLoader loader = new FXMLLoader(getClass().getResource("PrimaPagina.fxml"));
            Parent root = loader.load();

            // Configura la scena
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);

            // Chiudi la finestra corrente (AccessoGiocatori)
            Stage currentStage = (Stage) tornaIndietro.getScene().getWindow();
            currentStage.close();

            // Mostra la nuova finestra della vista precedente
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

 /*  public void controllaCodice() {
        String codice = codiceField.getText();
        codicePartitaGenerato = gestioneGiocatoriController.getCodicePartitaGenerato();
        // Controllo se il codice inserito è corretto
        if (!codice.equals(codicePartitaGenerato)) {
            mostraAlertErrore("Codice errato", "Inserisci un codice valido.");
        }
           else  if(codice.isEmpty()){
                mostraAlertErrore("Codice vuoto", "Inserisci un codice valido.");
            } else if (codice.charAt(0) == 'P') {
                try {
                    // Carica la vista del gioco da un file FXML
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("campoGioco.fxml"));
                    Parent root = loader.load();

                    // Configura la scena
                    Scene scene = new Scene(root);
                    Stage stage = new Stage();
                    stage.setScene(scene);

                    // Chiudi la finestra corrente (AccessoGiocatori)
                    Stage currentStage = (Stage) iniziaPartita.getScene().getWindow();
                    currentStage.close();

                    // Mostra la nuova finestra del gioco
                    stage.show();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
             else {
                 try {
                     // Carica la vista del gioco da un file FXML
                     FXMLLoader loader = new FXMLLoader(getClass().getResource("ModTorneo.fxml"));
                     Parent root = loader.load();

                     // Configura la scena
                     Scene scene = new Scene(root);
                     Stage stage = new Stage();
                     stage.setScene(scene);

                     // Chiudi la finestra corrente (AccessoGiocatori)
                     Stage currentStage = (Stage) iniziaPartita.getScene().getWindow();
                     currentStage.close();

                     // Mostra la nuova finestra del gioco
                     stage.show();
                 } catch (Exception e) {
                     e.printStackTrace();
                 }
             }

        } */

    private void mostraAlertErrore(String titolo, String messaggio) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titolo);
        alert.setHeaderText(null);
        alert.setContentText(messaggio);
        alert.showAndWait();
    }

    @FXML
    public void iniziaPartita(ActionEvent event) {
        //controllaCodice();

        //parte per jack da togliere
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("campoGioco.fxml"));
            Parent root = loader.load();

            // Configura la scena
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);

            // Chiudi la finestra corrente (AccessoGiocatori)
            Stage currentStage = (Stage) iniziaPartita.getScene().getWindow();
            currentStage.close();

            // Mostra la nuova finestra del gioco
            stage.show();
        } catch (
                Exception e) {
            e.printStackTrace();
        }
    }
}
