package com.example.piantalapianta3;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class
AccessoGiocatoriController {

    @FXML
    private TextField codiceField;
    @FXML
    private Button tornaIndietro;
    @FXML
    private Button iniziaPartita;
    public static List<Partecipante> listaGiocatoriPartita2 = new ArrayList<>();

    private static String codice_della_partita;
    private int lineCount = 0;
    private String codicePartitaGenerato = "";

    // Metodo per ottenere la lista condivisa
    public static List<Partecipante> getlistaGiocatoriPartita2() {
        return listaGiocatoriPartita2;
    }

    @FXML
    public void iniziaPartita(ActionEvent event) {
        SceltaModalitaPartiteController.setIndice(0);
        if (listaGiocatoriPartita2.isEmpty()) {
            popolaListaGiocatori();
        } else {
            listaGiocatoriPartita2.clear();
            popolaListaGiocatori();
        }
        //CampoGiocoController campoGiocoController = new CampoGiocoController(listaGiocatoriPartita2);
        stampaListaGiocatoriPartita();
        controllaCodice();

    }

    public void stampaListaGiocatoriPartita() {
        System.out.println("Lista dei giocatori della partita:");
        for (Partecipante giocatore : listaGiocatoriPartita2) {
            System.out.println(giocatore.getUsername());
        }
    }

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

    public void controllaCodice() {
        String codice = codiceField.getText();
        System.out.println("Codice pass: " + codice);
        String codiceTrovato = trovaCodice(codice);
        // Controllo se il codice è stato trovato nel file
        if (codiceTrovato != null) {
            codicePartitaGenerato = codiceTrovato;
        }
        if (codice.isEmpty()) {
            mostraAlertErrore("Codice vuoto", "Inserisci un codice valido.");
        }
        // Controllo se il codice inserito è corretto
        else if (!codice.equals(codicePartitaGenerato)) {
            mostraAlertErrore("Codice errato", "Inserisci un codice valido.");
        } else if (codice.charAt(0) == 'P') {
            codice_della_partita = codice;
            lineCount = 0;

            try (BufferedReader br = new BufferedReader(new FileReader(codice + ".txt"))) {
                while (br.readLine() != null) {
                    lineCount++;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            if (lineCount == 4) {
                ModificaLeaderBoard leaderBoard = new ModificaLeaderBoard();
                leaderBoard.aggiornaDatiGiocatori(listaGiocatoriPartita2);
                try {
                    System.out.println("Caricamento campoGioco.fxml");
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
            } else {
                mostraAlertErrore("Partita già iniziata", "La partita è già stata iniziata, per contniuarla l'amministratore deve accedere alla sezione 'CARICA PARTITA'");
            }
        } else if (codice.charAt(0) == 'T') {
            if (!leggiPrimaRiga(codice + ".txt").equals("TORNEO SALVATO")) {
            codice_della_partita = codice;
            ModTorneoController.indiceTorneo = 0;
           // lineCount = 0;

//            try (BufferedReader br = new BufferedReader(new FileReader(codice + ".txt"))) {
//                while (br.readLine() != null) {
//                    lineCount++;
//                }
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//            if (lineCount == 14) {
                try {
                    System.out.println("Caricamento ModTorneo.fxml");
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
            } else {
                mostraAlertErrore("Torneo già iniziato", "Il torneo è già stato iniziato, per contniuarlo l'amministratore deve acceddere alla sezione 'CARICA PARTITA'");
            }

        }
            // else mostraAlertErrore("Codice non trovato", "Inserisci un codice valido.");
    }

    public static String leggiPrimaRiga(String nomeFile) {
        String primaRiga = null;
        try (BufferedReader br = new BufferedReader(new FileReader(nomeFile))) {
            primaRiga = br.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return primaRiga;
    }

    public static String getCodice_della_partita(){
        return codice_della_partita;
    }

    public String trovaCodice(String codiceDaCercare) {
        String codiceTrovato = null;

        try (BufferedReader reader = new BufferedReader(new FileReader("LISTA DELLE PARTITE.txt"))) {
            String linea;
            while ((linea = reader.readLine()) != null && !linea.isEmpty()) {
                // Controlla se la linea contiene il codice cercato
                if (linea.equals(codiceDaCercare)) {
                    codiceTrovato = linea;
                    System.out.println("CODICE" + codiceTrovato + "TROVATO CON SUCCESSO NELLA LISTA DELLE PARTITE");
                    break;
                }
            }
        } catch (IOException e) {
            System.err.println("Errore durante la lettura del file LISTA DELLE PARTITE.txt: " + e.getMessage());
        }
        System.out.println("CODICE" + codiceTrovato);
        return codiceTrovato;
    }

    public void popolaListaGiocatori() {
        String codice = codiceField.getText();
        try (BufferedReader reader = new BufferedReader(new FileReader(codice + ".txt"))) {
            // Salta la prima linea che contiene il codice della partita
            reader.readLine();

            String nomeGiocatore;
            int i = 0;//si può cancellare
            while ((nomeGiocatore = reader.readLine()) != null && !nomeGiocatore.isEmpty()) {
                // Creazione dell'oggetto partecipante e aggiunta alla lista
                Partecipante partecipante;
                if (nomeGiocatore.startsWith("Bot")) {
                    partecipante = new BOT(nomeGiocatore);
                } else {
                    partecipante = new Giocatore(nomeGiocatore);
                }
                listaGiocatoriPartita2.add(partecipante);
                System.out.println(listaGiocatoriPartita2.get(i).getUsername());//si può cancellare
                i++;//si può cancellare
            }
        } catch (IOException e) {
            System.err.println("CODICE NON ESISTENTE: " + e.getMessage());
        }
    }

    private void mostraAlertErrore(String titolo, String messaggio) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titolo);
        alert.setHeaderText(null);
        alert.setContentText(messaggio);
        alert.showAndWait();
    }
}