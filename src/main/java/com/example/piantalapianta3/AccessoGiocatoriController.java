package com.example.piantalapianta3;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.controlsfx.control.action.Action;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class AccessoGiocatoriController {

    @FXML
    private TextField usernameField;

    @FXML
    private Label errorLabel;

    @FXML
    private TextField codiceField;

    @FXML
    private Button verificaCodiceButton;

    @FXML
    private Button fineButton;

    @FXML
    private Button settareUtentiButton;

    private List<String> listaGiocatoriPartita = new ArrayList<>();
    private static final String nomeFile = "giocatori.txt";

    private static final int MAX_GIOCATORI = 3;

    private boolean partitaInCorso = false;


    private GestioneGiocatoriController gestioneGiocatoriController;

    private String codiceGenerato = GestioneGiocatoriController.getCodiceGenerato();
    private String codiceGeneratoTorneo = SchermataTorneoController.getCodiceGenerato();

    // Metodo per inizializzare il controller
    public void initialize() {
        gestioneGiocatoriController = new GestioneGiocatoriController();
    }


    @FXML
      public void aggiungiGiocatore() {
        int numGiocatoriUmani = (int) listaGiocatoriPartita.stream().filter(username -> !username.startsWith("Bot")).count();
        int numGiocatoriTotali = listaGiocatoriPartita.size();

        if (numGiocatoriTotali >= MAX_GIOCATORI) {
            System.out.println("Errore: Numero massimo di giocatori (" + MAX_GIOCATORI + ") raggiunto.");
            return;
        }

        if (numGiocatoriUmani >= MAX_GIOCATORI - 1) {
            System.out.println("Errore: Numero massimo di giocatori umani (" + (MAX_GIOCATORI - 1) + ") raggiunto.");
            return;
        }

        String username = usernameField.getText().trim();

        if (username.isEmpty()) {
            System.out.println("Inserire un username valido.");
            return;
        }

        // Verifica se l'username è già presente nel file
        boolean usernamePresente = false;
        String palmares = "";
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith(username + ":")) {
                    usernamePresente = true;
                    palmares = line.substring(username.length() + 1); // Ottieni il palmares dall'indice successivo
                    break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (!usernamePresente) {
            // Nuovo username, aggiungi con palmares iniziale
            listaGiocatoriPartita.add(username);
            aggiungiUsernameAlFile(username + ":0,0,0,0"); // Palmares iniziale: 0 partite giocate, 0 vinte, 0 tornei giocati, 0 vinti
            System.out.println("Nuovo utente aggiunto alla lista partita: " + username);
        } else {
            // Username già presente, aggiorna il palmares
            int partiteGiocate = 0;
            int partiteVinte = 0;
            int torneiGiocati = 0;
            int torneiVinti = 0;

            // Verifica e imposta i valori del palmares
            if (palmares.matches("\\d+,\\d+,\\d+,\\d+")) {
                String[] palmaresArray = palmares.split(",");
                partiteGiocate = Integer.parseInt(palmaresArray[0]);
                partiteVinte = Integer.parseInt(palmaresArray[1]);
                torneiGiocati = Integer.parseInt(palmaresArray[2]);
                torneiVinti = Integer.parseInt(palmaresArray[3]);
            } else {
                System.out.println("Errore nel formato del palmares per l'utente: " + username);
            }

            // Aggiorna i risultati
            partiteGiocate++;
            // Aggiungi la logica per aggiornare anche partiteVinte, torneiGiocati, torneiVinti se necessario

            String nuovoPalmares = partiteGiocate + "," + partiteVinte + "," + torneiGiocati + "," + torneiVinti;
            aggiornaPalmares(username, nuovoPalmares);
            System.out.println("Utente già presente. Palmares aggiornato per: " + username);
        }

        // Aggiungi i bot se necessario
        int postiDisponibili = MAX_GIOCATORI - listaGiocatoriPartita.size();
        int numBotDaAggiungere = Math.min(MAX_GIOCATORI - numGiocatoriTotali, postiDisponibili);
        for (int i = 0; i < numBotDaAggiungere; i++) {
            String botUsername = "Bot" + (listaGiocatoriPartita.size() + 1); // Username sequenziale per i bot
            listaGiocatoriPartita.add(botUsername);
            aggiungiUsernameAlFile(botUsername + ":0,0,0,0"); // Aggiungi bot al file con palmares iniziale
            System.out.println("Bot aggiunto: " + botUsername);
        }

        usernameField.clear();
    }






    // Metodi per aggiungere al file, verificare l'esistenza dell'username, ecc., come prima

    // Metodo per aggiornare il palmares dell'username nel file
    private void aggiornaPalmares(String username, String nuovoPalmares) {
        List<String> updatedLines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith(username + ":")) {
                    line = username + ":" + nuovoPalmares;
                }
                updatedLines.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeFile))) {
            for (String line : updatedLines) {
                writer.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }
    }


    @FXML
    private void handleVerificaCodiceButtonAction(ActionEvent event) {
        String username = usernameField.getText();
        String codiceInserito = codiceField.getText();

        if (username.isEmpty()) {
            System.out.println("Errore: Nome utente non può essere vuoto. Si prega di inserire un nome utente.");
            return; //se il campo dell'username è vuoto, verrà stampato un messaggio di errore e il flusso del codice verrà interrotto,
        }          // impedendo all'utente di procedere fino a quando non inserisce un nome utente valido.

        if (codiceInserito != null && (codiceInserito.equals(codiceGenerato) || codiceInserito.equals(codiceGeneratoTorneo))) {
            System.out.println("Codice Partita corretto");

            if (!usernameEsistente(username)) {
                aggiungiUsernameAlFile(username);
                listaGiocatoriPartita.add(username);
                System.out.println("Utente aggiunto alla lista partita: " + username);
            } else {
                incrementaPartiteGiocate(username);
                System.out.println("Utente già presente nel file. Partite giocate incrementate per: " + username);
            }
        } else {
            System.out.println("Codice errato. Verifica il codice e riprova.");
        }
    }


    private void aggiungiUsernameAlFile(String username) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeFile, true))) {
            writer.println(username + ":1"); // Numero di partite giocate inizializzato a 1
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private boolean usernameEsistente(String username) {
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith(username + ":")) {
                    return true; // Restituisce true se l'username è già presente nel file
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false; // Restituisce false se l'username non è presente nel file
    }

    private void incrementaPartiteGiocate(String username) {
        // Lista per tenere traccia delle righe da scrivere nel nuovo file
        List<String> updatedLines = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(nomeFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Divide la riga in username e numero di partite giocate
                String[] parts = line.split(":");
                if (parts.length == 2) {
                    String currentUsername = parts[0];
                    int partiteGiocate = Integer.parseInt(parts[1]);

                    if (currentUsername.equals(username)) {
                        // Incrementa il numero di partite giocate per l'username corrente
                        partiteGiocate++;
                        line = username + ":" + partiteGiocate;
                    }
                }
                updatedLines.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        // Scrivi le righe aggiornate nel file principale
        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeFile))) {
            for (String line : updatedLines) {
                writer.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        //System.out.println("Partite giocate aggiornate per " + username);
    }



    // Metodo per tornare alla pagina precedente (PrimaPagina.fxml)
    public void tornaIndietro(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("PrimaPagina.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    // Metodo per iniziare una nuova partita e passare alla schermata del campo di gioco (Campo_gioco.fxml)

    public void iniziaPartita(ActionEvent event) throws IOException {
        if (listaGiocatoriPartita.isEmpty()) {
            errorLabel.setText("Errore: Nessun giocatore presente nella partita.");
            return;
        }

        int numGiocatoriUmani = (int) listaGiocatoriPartita.stream().filter(username -> !username.startsWith("Bot")).count();
        int numBot = listaGiocatoriPartita.size() - numGiocatoriUmani;

        if (numGiocatoriUmani + numBot >= 3) {
            Node source = (Node) event.getSource();
            Stage stage = (Stage) source.getScene().getWindow();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("CampoGioco.fxml"));
            Parent root = loader.load();

            CampoGiocoController controller = loader.getController();
            controller.setListaGiocatori(listaGiocatoriPartita);

            stage.setScene(new Scene(root));
            stage.show();
        } else {
            errorLabel.setText("Errore: Per iniziare la partita servono almeno 3 giocatori.");
        }
    }

    public void setListaGiocatori(List<String> listaGiocatori) {
        this.listaGiocatoriPartita = listaGiocatori;
        mostraListaGiocatori();
    }

    private void mostraListaGiocatori() {
        System.out.println("Lista giocatori nella partita:");
        for (String giocatore : listaGiocatoriPartita) {
            System.out.println("- " + giocatore);
        }
    }

}
