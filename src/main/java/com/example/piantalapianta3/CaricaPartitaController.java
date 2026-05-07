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
        @FXML
        private TextField codiceField;
        @FXML
        private Button tornaIndietro;

        public static List<Partecipante> listaGiocatoriPartita2 = new ArrayList<>();

        private static String codicePartita;

        private int lineCount;

        private String codicePartitaGenerato = "";

        public static List<Partecipante> getlistaGiocatoriPartita2() {
            return listaGiocatoriPartita2;
        }

        @FXML
        public void tornaIndietro(ActionEvent event) {
            try {

                FXMLLoader loader = new FXMLLoader(getClass().getResource("PrimaPagina.fxml"));
                Parent root = loader.load();


                Scene scene = new Scene(root);
                Stage stage = new Stage();
                stage.setScene(scene);


                Stage currentStage = (Stage) tornaIndietro.getScene().getWindow();
                currentStage.close();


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

        public static String leggiPrimaRiga(String nomeFile) {
            String primaRiga = null;
            try (BufferedReader br = new BufferedReader(new FileReader(nomeFile))) {
                primaRiga = br.readLine();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return primaRiga;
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
             else if (codicePartita.charAt(0) == 'T') mostraAlertErrore("Codice Errato", "Devi inserire il codice di una partita classica, per caricare un torneo andare nella sezione 'CARICA TORNEO'");
             else if (leggiPrimaRiga(codicePartita + ".txt").equals("PARTITA FINITA")) mostraAlertErrore("PARTITA FINITA", "La partita selezionata è già stata FINITA");
             else if (codicePartita.startsWith("PC")) {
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
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }

                    try {

                        FXMLLoader loader = new FXMLLoader(getClass().getResource("campoGioco.fxml"));
                        Parent root = loader.load();

                        Scene scene = new Scene(root);
                        Stage stage = new Stage();
                        stage.setScene(scene);

                        Stage currentStage = (Stage) codiceField.getScene().getWindow();
                        currentStage.close();

                        stage.show();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    mostraAlertErrore("Partita ancora non iniziata", "La partita non è ancora stata iniziata, per iniziarla si deve accedere alla sezione 'GIOCATORE'");
                }
            }
             else {
                 mostraAlertErrore("CODICE ERRATO", "Non puoi caricare una partita di un torneo, per accedervi devi caricare direttamente il torneo");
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
            Stage stageAttuale = (Stage) ((Node) event.getSource()).getScene().getWindow();
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("SceltaModalitaPartite.fxml"));
                Parent root = loader.load();

                Scene scene = new Scene(root);

                Stage stagePrecedente = new Stage();
                stagePrecedente.setScene(scene);

                stageAttuale.close();

                stagePrecedente.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

    }