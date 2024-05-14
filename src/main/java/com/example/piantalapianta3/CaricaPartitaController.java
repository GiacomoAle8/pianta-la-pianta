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

        private static String codice_della_partita;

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

        public void handleCaricaPartita (ActionEvent event){
            String codicePartita = codiceField.getText();
            try {
                String fileName = codicePartita + ".txt";
                BufferedReader reader = new BufferedReader(new FileReader(fileName));
                for (int i = 0; i < 14; i = i + 7) {
                    String nomeGiocatore = (reader.readLine());
                    listaGiocatoriPartita2.add(new Giocatore(nomeGiocatore));
                    System.out.println(listaGiocatoriPartita2.get(i).getUsername());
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
                Stage currentStage = (Stage) handleCaricaPartita.getScene().getWindow();
                currentStage.close();

                // Mostra la nuova finestra del gioco
                stage.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        public static String getCodice_della_partita(){
            return codicePartita;
        }

    }
        /*public void controllaCodice() {
            String codice = codiceField.getText();
            System.out.println("Codice pass: " + codice);
            String codiceTrovato = trovaCodice(codice);
            // Controllo se il codice è stato trovato nel file
            if (codiceTrovato != null) {
                codicePartitaGenerato = codiceTrovato;
            }
            // Controllo se il codice inserito è corretto
            if (!codice.equals(codicePartitaGenerato)) {
                mostraAlertErrore("Codice errato", "Inserisci un codice valido.");
            } else if (codice.isEmpty()) {
                mostraAlertErrore("Codice vuoto", "Inserisci un codice valido.");
            } else if (codice.charAt(0) == 'P') {
                codice_della_partita = codice;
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
            } else {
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

        }


        public static String getCodice_della_partita() {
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
                        break;
                    }
                }
            } catch (IOException e) {
                System.err.println("Errore durante la lettura del file LISTA DELLE PARTITE.txt: " + e.getMessage());
            }
            System.out.println(" capirew" + codiceTrovato);
            System.out.println("CAPIRE" + codiceTrovato);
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
    }*/



