package com.example.piantalapianta3;


import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.net.URL;
import java.util.List;
import java.util.Random;
import java.util.ResourceBundle;

/*public class SchermataTorneoController implements Initializable {

    @FXML
    private TextField codicePartitaField;

    @FXML
    private ChoiceBox<Integer> numeroGiocatori;

    @FXML
    private Label labelMaxGiocatori;

    private int maxGiocatoriPerPartita;

    private static String codicePartitaGenerato;
    private List<String> listaGiocatori = new ArrayList<>();

    // Utilizziamo un Singleton per condividere il codice
   // private SharedData sharedData = SharedData.getInstance();

    private int maxGiocatori;

    public void setMaxGiocatori(int maxGiocatori) {
        this.maxGiocatoriPerPartita = maxGiocatori;
        labelMaxGiocatori.setText("Max Giocatori: " + maxGiocatori);
    }


    public void initialize(URL arg0, ResourceBundle arg1) {
        numeroGiocatori.getItems().addAll(1, 2, 3, 4, 5, 6, 7, 8, 9);
        numeroGiocatori.setValue(1); // Imposta il valore predefinito
    }

    @FXML
    private void generaCodice() {
        // Logica per generare un codice casuale solo se non è già stato generato
        codicePartitaGenerato = generareCodiceCasuale();
        // Imposta il codice generato nella SharedData
        //sharedData.setCodiceGenerato(codicePartitaGenerato);
        // Imposta il codice generato nel TextField
        codicePartitaField.setText(codicePartitaGenerato);
    }

    public static String getCodiceGenerato() {
        return codicePartitaGenerato;
    }

    @FXML
    private void aggiungiAllaPartita() {
        // Aggiunge i giocatori alla lista solo se c'è spazio disponibile
        int numGiocatori = numeroGiocatori.getValue();

        if (listaGiocatori.size() + numGiocatori <= maxGiocatoriPerPartita) {
            for (int i = 0; i < numGiocatori; i++) {
                String username = "Giocatore" + (i + 1);  // Puoi personalizzare il formato dell'username
                listaGiocatori.add(username);
                System.out.println("Giocatore aggiunto: " + username);
            }
            // Pulisce il campo username per il prossimo inserimento
            codicePartitaField.clear();
        } else {
            System.out.println("Hai già aggiunto il numero massimo di giocatori per questa partita.");
        }
    }



    private String generareCodiceCasuale() {
        // Implementazione del generatore di codici casuale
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

    @FXML
    private void logOut(ActionEvent event) {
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
}*/














public class SchermataTorneoController {

    @FXML
    private TextField codicePartitaField;

    @FXML
    private TextField usernameGiocatoreField;

    @FXML
    private Button GeneraCodice;

    @FXML
    private Button logoutButton;

    @FXML
    private Button aggiungiGiocatoreButton;

    @FXML
    private Button generatoreCodiceButton;

    @FXML
    private TextField usernameField;

    @FXML
    private Button creaTorneoButton;

    private Torneo torneo;


    private String codiceTorneo;
    private List<String> giocatoriTorneo = new ArrayList<>();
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

    // Metodo chiamato quando si genera il codice del torneo
    @FXML
    private void generaCodice() {
        codiceTorneo = generareCodiceCasuale();
        codicePartitaField.setText(codiceTorneo);
    }

    // Metodo chiamato quando si aggiunge un giocatore al torneo
    @FXML
    private void aggiungiGiocatore() {
        String username = usernameField.getText();
        if (username.isEmpty()) {
            mostraMessaggioErrore("Inserire un username");
        }
        else {
            Partecipante nuovoGiocatore = new Partecipante(username); // Creazione di un nuovo giocatore
            torneo.aggiungiGiocatore(nuovoGiocatore); // Aggiunta del nuovo giocatore al torneo
            System.out.println(username + " aggiunto al torneo");
            usernameField.clear();
        }
    }

    // Metodo chiamato quando si fa il logout
    @FXML
    private void logOut(ActionEvent event) {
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

    // Metodo chiamato quando si crea il torneo
    @FXML
    private void creaTorneo() {
        // Crea un nuovo torneo con il codice generato
        String codiceTorneo = codicePartitaField.getText();
        torneo = new Torneo(codiceTorneo);

        // Aggiungi i giocatori al torneo
        if (torneo.giocatori.isEmpty()) {
            // Se non ci sono giocatori reali, aggiungi 9 bot direttamente
            for (int i = 0; i < 9; i++) {
                String usernameBot = "Bot" + (i + 1);
                BOT bot = new BOT(usernameBot);
                torneo.aggiungiGiocatore(bot);
            }
        } else {
            // Se ci sono giocatori reali, controlla se sono meno di 9 e aggiungi i bot necessari
            int numGiocatori = torneo.giocatori.size();
            if (numGiocatori < 9) {
                int numBotDaAggiungere = 9 - numGiocatori;
                for (int i = 0; i < numBotDaAggiungere; i++) {
                    String usernameBot = "Bot" + (i + 1);
                    BOT bot = new BOT(usernameBot);
                    torneo.aggiungiGiocatore(bot);
                }
            }
        }

        // Crea le partite del torneo
        torneo.creaPartite();

        // Altre operazioni, se necessario

        // Mostra un messaggio di conferma
        mostraMessaggioConferma("Torneo creato con successo");
    }

}
