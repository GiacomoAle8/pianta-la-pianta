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

    public class CaricaPartitaController {
        private static final String FILE_GIOCATORI = "giocatori.txt"; //Leaderboard
        @FXML
        private TextField codiceField;
        @FXML
        private Button tornaIndietro;
        @FXML
        private Button handleCaricaPartita;
        public static List<Partecipante> listaGiocatoriPartita2 = new ArrayList<>();

        private static String codicePartita;
        private int lineCount;

        private String codicePartitaGenerato = "";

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

        public void handleCaricaPartita(ActionEvent event) {
            codicePartita = codiceField.getText();
            String codiceTrovato = trovaCodice(codicePartita);
            if (codiceTrovato != null) {
                codicePartitaGenerato = codiceTrovato;
            }
            if (codicePartita.isEmpty()) {
                mostraAlertErrore("Codice vuoto", "Inserisci un codice valido.");
            }
            // Controllo se il codice inserito è corretto
            else if (!codicePartita.equals(codicePartitaGenerato)) {
                mostraAlertErrore("Codice errato", "Inserisci un codice valido.");
            }
             else if (codicePartita.charAt(0) == 'T') mostraAlertErrore("Codice Errato", "Devi inserire il codice di un torneo,  non di una partita");
             else if (codicePartita.charAt(0) == 'P') {
                lineCount = 0;

                try (BufferedReader br = new BufferedReader(new FileReader(codicePartita + ".txt"))) {
                    while (br.readLine() != null) {
                        lineCount++;
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
                if (lineCount > 4) {
                    try {
                        String fileName = codicePartita + ".txt";
                        BufferedReader reader = new BufferedReader(new FileReader(fileName));
                        for (int i = 0; i < 3; i++) {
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
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("campoGioco.fxml"));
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
                    mostraAlertErrore("Partita ancora non iniziata", "La partita non è ancora stata iniziata, per iniziarla si deve accedere alla sezione 'GIOCATORE'");
                }
            }
        }

        public static String getCodice_della_partita(){
            return codicePartita;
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