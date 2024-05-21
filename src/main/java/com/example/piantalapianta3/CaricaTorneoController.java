package com.example.piantalapianta3;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CaricaTorneoController {
    private static final String FILE_GIOCATORI = "giocatori.txt"; //Leaderboard
    @FXML
    private TextField codiceField;
    @FXML
    private Button tornaIndietro;
    @FXML
    private Button handleCaricaTorneo;
    public static List<Partecipante> listaGiocatoriPartita2 = new ArrayList<>();

    private static String codiceTorneo;
    private int lineCount;

    private String codiceTorneoGenerato = "";

    // Metodo per ottenere la lista condivisa
    public static List<Partecipante> getlistaGiocatoriPartita2() {
        return listaGiocatoriPartita2;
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

    public void handleCaricaTorneo(ActionEvent event) {
        codiceTorneo = codiceField.getText();
        String codiceTrovato = trovaCodice(codiceTorneo);
        if (codiceTrovato != null) {
            codiceTorneoGenerato = codiceTrovato;
        }
        if (codiceTorneo.isEmpty()) {
            mostraAlertErrore("Codice vuoto", "Inserisci un codice valido.");
        }
        // Controllo se il codice inserito è corretto
        else if (!codiceTorneo.equals(codiceTorneoGenerato)) {
            mostraAlertErrore("Codice errato", "Inserisci un codice valido.");
        } else if (codiceTorneo.charAt(0) == 'P') {
            lineCount = 0;

            try (BufferedReader br = new BufferedReader(new FileReader(codiceTorneo + ".txt"))) {
                while (br.readLine() != null) {
                    lineCount++;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            if (lineCount > 14) {
                try {
                    String fileName = codiceTorneo + ".txt";
                    BufferedReader reader = new BufferedReader(new FileReader(fileName));
                    for (int i = 1; i < 10; i++) {
                        String nomeGiocatore = (reader.readLine());
                        Partecipante partecipante;
                        if (nomeGiocatore.startsWith("Bot")) {
                            partecipante = new BOT(nomeGiocatore);
                        } else {
                            partecipante = new Giocatore(nomeGiocatore);
                        }
                        listaGiocatoriPartita2.add(partecipante);
                        System.out.println(listaGiocatoriPartita2.get(i).getUsername());//si può cancellare
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }

                try {
                    // Carica la vista del gioco da un file FXML
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("ModTorneo.fxml"));
                    Parent root = loader.load();

                    // Configura la scena
                    Scene scene = new Scene(root);
                    Stage stage = new Stage();
                    stage.setScene(scene);

                    // Chiudi la finestra corrente (AccessoGiocatori)
                    Stage currentStage = (Stage) codiceField.getScene().getWindow();
                    currentStage.close();

                    // Mostra la nuova finestra del gioco
                    stage.show();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                mostraAlertErrore("Torneo ancora non iniziato", "Il torneo non è ancora stao iniziato, per iniziarlo si deve accedere alla sezione 'GIOCATORE'");
            }
        }
    }

    public static String getCodice_della_partita(){
        return codiceTorneo;
    }


    private void mostraAlertErrore(String titolo, String messaggio) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titolo);
        alert.setHeaderText(null);
        alert.setContentText(messaggio);
        alert.showAndWait();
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