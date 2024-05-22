package com.example.piantalapianta3;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.io.*;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.ArrayList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.util.ResourceBundle;
import javafx.application.Platform;

public class ModTorneoController implements Initializable {

    @FXML
    private Label giocatore1Label;

    @FXML
    private Label giocatore2Label;

    @FXML
    private Label giocatore3Label;

    @FXML
    private Label giocatore4Label;

    @FXML
    private Label giocatore5Label;

    @FXML
    private Label giocatore6Label;

    @FXML
    private Label giocatore7Label;

    @FXML
    private Label giocatore8Label;

    @FXML
    private Label giocatore9Label;

    @FXML
    private Label labelVincitorePartita1 = null;

    @FXML
    private Label labelVincitorePartita2= null;

    @FXML
    private Label labelVincitorePartita3 = null;

    @FXML
    private Label labelVincitoreFinale = null;

    public static boolean torneoIniziato = false;

    @FXML
    private Button partita1;
    @FXML
    private Button partita2;
    @FXML
    private Button partita3;
    @FXML
    private Button partita4;

    @FXML
    private Label codiceLabel1;
    @FXML
    private Label codiceLabel2;
    @FXML
    private Label codiceLabel3;
    @FXML
    private Label codiceLabel4;
    @FXML
    private Label codiceTorneoLabel;

    private static String codiceFilePartita;
    private String g1FilePartita;
    private String g2FilePartita;
    private String g3FilePartita;
    private static String fileName;

    public static int indiceTorneo;


    // Lista dei partecipanti del torneo
    private static List<Partecipante> listaGiocatoriPartita2 = new ArrayList<>(3);

    // Lista per memorizzare gli username dei vincitori delle partite
    private List<String> vincitoriPartite = new ArrayList<>();

    private static String codiceTorneo;

    // private static String fileNameTorneoIniziato = CampoGiocoController.getCodiceTorneoIniziato();


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        partita4.setVisible(false);
        System.out.println("Labela numero 1:"+labelVincitorePartita1.getText());
        System.out.println("LABEL NUMERO 2:"+labelVincitorePartita2.getText());
        System.out.println(labelVincitorePartita3.getText());
        System.out.println("INDICE DEL TORNEO" + indiceTorneo);
        if(indiceTorneo == 0) {
            codiceTorneo = AccessoGiocatoriController.getCodice_della_partita();
            readFileAndSetLabels(codiceTorneo + ".txt");
            setBottoni();
        }
        else if(indiceTorneo == 1){
            codiceTorneo = CaricaTorneoController.getCodice_della_partita();
            readFileAndSetLabels(codiceTorneo + ".txt");
            setBottoni();

        }
        else{
            System.out.println("ne 0 ne 1");
        }
    }
    public void setBottoni(){
        if(!labelVincitorePartita1.getText().isEmpty()) partita1.setVisible(false);
        if(!labelVincitorePartita2.getText().isEmpty()) partita2.setVisible(false);
        if(!labelVincitorePartita3.getText().isEmpty()) partita3.setVisible(false);
        if(!labelVincitorePartita1.getText().isEmpty() && !labelVincitorePartita2.getText().isEmpty() && !labelVincitorePartita3.getText().isEmpty() && labelVincitoreFinale.getText().isEmpty())
            partita4.setVisible(true);
    }

//    public static String leggiPrimaRiga(String nomeFile) {
//        String primaRiga = null;
//        try (BufferedReader br = new BufferedReader(new FileReader(nomeFile))) {
//            primaRiga = br.readLine();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//        return primaRiga;
//    }


    private void readFileAndSetLabels(String filePath) {
        System.out.println(codiceTorneo);
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            codiceTorneoLabel.setText(codiceTorneo);
            // LEGGE LE PRIME 18 RIGHE
            for (int i = 0; i < 18; i++) {
                String line = br.readLine();
                if (line == null) {
                    break;
                }
                setLabelText(i, line);

            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    private void setLabelText(int index, String text) {
        switch (index) {
            case 0 -> System.out.println(text);
            case 1 -> giocatore1Label.setText(text);
            case 2 -> giocatore2Label.setText(text);
            case 3 -> giocatore3Label.setText(text);
            case 4 -> giocatore4Label.setText(text);
            case 5 -> giocatore5Label.setText(text);
            case 6 -> giocatore6Label.setText(text);
            case 7 -> giocatore7Label.setText(text);
            case 8 -> giocatore8Label.setText(text);
            case 9 -> giocatore9Label.setText(text);
            case 10 -> codiceLabel1.setText(text);
            case 11 -> codiceLabel2.setText(text);
            case 12 -> codiceLabel3.setText(text);
            case 13 -> codiceLabel4.setText(text);
            case 14 -> setLabelVincitori(text);
            case 15 -> setLabelVincitori(text);
            case 16 -> setLabelVincitori(text);
            case 17 -> aggiornaVincitoreTorneo(text);
            default -> throw new IllegalArgumentException("Invalid index: " + index);
        }
    }


    private void setLabelVincitori(String vincitore) {
        if(vincitore.equals(giocatore1Label.getText()) || vincitore.equals(giocatore2Label.getText()) || vincitore.equals(giocatore3Label.getText()))
            labelVincitorePartita1.setText(vincitore);
        else if (vincitore.equals(giocatore4Label.getText()) || vincitore.equals(giocatore5Label.getText()) || vincitore.equals(giocatore6Label.getText()))
            labelVincitorePartita2.setText(vincitore);
        else if (vincitore.equals(giocatore7Label.getText()) || vincitore.equals(giocatore8Label.getText()) || vincitore.equals(giocatore9Label.getText()))
            labelVincitorePartita3.setText(vincitore);
        else if(vincitore.equals("TORNEO SALVATO"))
            System.out.println("QUESTO è UN TORNEO SALVATO");
    }
    private  void aggiornaVincitoreTorneo(String vincitore){
        ModificaLeaderBoard modificaLeaderBoard = new ModificaLeaderBoard();
        if (vincitore.equals(labelVincitorePartita1.getText()) || vincitore.equals(labelVincitorePartita2.getText()) || vincitore.equals(labelVincitorePartita3.getText())){
            modificaLeaderBoard.aggiornaDatiVincitoreTorneo(vincitore);
            labelVincitoreFinale.setText(vincitore);
        }
    }


    @FXML
    private void handleButtonClick(ActionEvent event) {
        System.out.println("HAI CLICCATO UN PULSANTE!");
        Button clickedButton = (Button) event.getSource();
        fileName = "";

        switch (clickedButton.getId()) {
            case "partita1":
                System.out.println("entro in partita 1");
                fileName = codiceLabel1.getText() + ".txt";
                codiceFilePartita = codiceLabel1.getText();
                g1FilePartita = giocatore1Label.getText();
                g2FilePartita = giocatore2Label.getText();
                g3FilePartita = giocatore3Label.getText();
                riconosciChi();
                break;
            case "partita2":
                System.out.println("entro in partita 2");
                fileName = codiceLabel2.getText() + ".txt";
                codiceFilePartita = codiceLabel2.getText();
                g1FilePartita = giocatore4Label.getText();
                g2FilePartita = giocatore5Label.getText();
                g3FilePartita = giocatore6Label.getText();
                riconosciChi();

                break;
            case "partita3":
                System.out.println("entro in partita 3");
                fileName = codiceLabel3.getText() + ".txt";
                codiceFilePartita = codiceLabel3.getText();
                g1FilePartita = giocatore7Label.getText();
                g2FilePartita = giocatore8Label.getText();
                g3FilePartita = giocatore9Label.getText();
                riconosciChi();

                break;
            case "partita4":
                System.out.println("entro in partita 4");
                fileName = codiceLabel4.getText() + ".txt";
                codiceFilePartita = codiceLabel4.getText();
                g1FilePartita = labelVincitorePartita1.getText();
                g2FilePartita = labelVincitorePartita2.getText();
                g3FilePartita = labelVincitorePartita3.getText();
                riconosciChi();

                break;
            default:
                System.out.println("Unknown button clicked");

                return;
        }
        boolean partitaSalvata=false;
        try (BufferedReader reader = new BufferedReader(new FileReader("LISTA DELLE PARTITE.txt"))) {
            String linea;

            while ((linea = reader.readLine()) != null && !linea.isEmpty()) {
                // Controlla se la linea contiene il codice cercato

                if (linea.equals(codiceFilePartita)) {
                    String codiceTrovato = linea;
                    System.out.println("CODICE" + codiceTrovato + "TROVATO CON SUCCESSO NELLA LISTA DELLE PARTITE");
                    if(!partitaTorneoSalvata(fileName)) {
                        CampoGiocoController.indiceModalitaPartita = 0;
                    }
                    else CampoGiocoController.indiceModalitaPartita = 2;

                    partitaSalvata=true;
                    break;
                }
            }
            reader.close();
        }catch (IOException e) {
                System.err.println("Errore durante la lettura del file LISTA DELLE PARTITE.txt: " + e.getMessage());
        }
        if(!partitaSalvata) {
            CampoGiocoController.indiceModalitaPartita = 0;
            createFile(fileName, codiceFilePartita, g1FilePartita, g2FilePartita, g3FilePartita);
            ModificaLeaderBoard modificaLeaderBoard = new ModificaLeaderBoard();
            modificaLeaderBoard.aggiornaDatiGiocatori(listaGiocatoriPartita2);
            aggiungiPartitaAlFileListaPartita(codiceFilePartita);
        }

        loadGameField(event);
    }
    private void aggiungiPartitaAlFileListaPartita(String codicePartita) {
        String nomeFileListaPartite = "LISTA DELLE PARTITE.txt";

        try (BufferedWriter writerListaPartite = new BufferedWriter(new FileWriter(nomeFileListaPartite, true))) {

            writerListaPartite.write(codicePartita);
            writerListaPartite.newLine();

            System.out.println("Codice della partita aggiunto al file: " + nomeFileListaPartite);
        } catch (IOException e) {
            System.err.println("Errore durante l'aggiunta del codice della partita al file: " + e.getMessage());
        }
    }

    public boolean partitaTorneoSalvata(String nomeFile){
        boolean partita_salvata = false;
        int lineCount = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            while (br.readLine() != null) {
                lineCount++;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (lineCount > 4) {
            partita_salvata = true;

        }
        return partita_salvata;
    }

    public static String getCodicePartitaTorneo() {
        return codiceFilePartita;
    }

    private void createFile(String fileName, String codiceFilePartita, String giocatore1, String giocatore2, String giocatore3) {
        try {
            FileWriter fileWriter = new FileWriter(fileName);
            fileWriter.write(codiceFilePartita + "\n");
            fileWriter.write(giocatore1 + "\n");
            fileWriter.write(giocatore2 + "\n");
            fileWriter.write(giocatore3 + "\n");
            //fileWriter.write(codTorneo + "\n");


            fileWriter.close();
        } catch (IOException e) {
            System.out.println("errore.");
            e.printStackTrace();
        }
    }

    private void loadGameField(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("campoGioco.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void riconosciChi() {
        Partecipante partecipante;
        listaGiocatoriPartita2.clear();
        if (g1FilePartita.startsWith("Bot")) {
            partecipante = new BOT(g1FilePartita);
        } else {
            partecipante = new Giocatore(g1FilePartita);
        }
        listaGiocatoriPartita2.add(partecipante);
        if (g2FilePartita.startsWith("Bot")) {
            partecipante = new BOT(g2FilePartita);
        } else {
            partecipante = new Giocatore(g2FilePartita);
        }
        listaGiocatoriPartita2.add(partecipante);
        if (g3FilePartita.startsWith("Bot")) {
            partecipante = new BOT(g3FilePartita);
        } else {
            partecipante = new Giocatore(g3FilePartita);
        }
        listaGiocatoriPartita2.add(partecipante);
        for(int i=0;i<3;i++) {
            System.out.println(listaGiocatoriPartita2.get(i).getUsername());//si può cancellare
        }

    }
    public static List<Partecipante> getlistaGiocatoriPartita2() {
        return listaGiocatoriPartita2;
    }
    public static String getCodiceTorneo(){
        return codiceTorneo;
    }

    public void updateWinnersAndReload() {
        readFileAndSetLabels(codiceTorneo); // Rilegge il file per aggiornare le etichette
        reloadTournamentScreen();       // Ricarica la schermata del torneo
    }

    private void reloadTournamentScreen() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("modTorneo.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) codiceTorneoLabel.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void aggiornaSchermataTorneo(String giocatore_vincente){
        // torneoIniziato = true;
        System.out.println(giocatore_vincente + "prima del try");
        ModificaLeaderBoard modificaLeaderBoard = new ModificaLeaderBoard();
        modificaLeaderBoard.aggiornaDatiVincitore(giocatore_vincente);
        System.out.println("METODO AGGIORNASCHERMATATORNEO arrivo al metodo aggiornaschermatatorneo");
        try{
            BufferedWriter scrivo = new BufferedWriter(new FileWriter(codiceTorneo + ".txt", true));
            System.out.println(codiceTorneo + ".txt");
            scrivo.write(giocatore_vincente + "\n");
            System.out.println(giocatore_vincente + " dentro il try");
            System.out.println("METODO AGGIORNASCHERMATATORNEO Entrato nel try");
            scrivo.close();
        }catch (IOException e){
            System.out.println("METODO AGGIORNASCHERMATATORNEO errore nella lettura file");
            e.printStackTrace();
        }
        System.out.println(giocatore_vincente + "dopo il try");


    }

    @FXML
    public void handleLeaderBoard(ActionEvent event) {
        try {
            // Carica il file FXML della nuova schermata
            FXMLLoader loader = new FXMLLoader(getClass().getResource("LeaderBoard.fxml"));
            Parent root = loader.load();
            // Configura la scena
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void salvaTorneo(){
            System.out.println(codiceTorneo + ".txt");
            String newFirstLine = "TORNEO SALVATO";

            try {
                List<String> lines = Files.readAllLines(Paths.get(codiceTorneo + ".txt"));

                // Modifica la prima riga
                if (!lines.isEmpty()) {
                    lines.set(0, newFirstLine);
                }

                // Scrivi nuovamente tutte le righe nel file
                Files.write(Paths.get(codiceTorneo + ".txt"), lines, StandardOpenOption.TRUNCATE_EXISTING); //StandardOpenOption.TRUNCATE_EXISTING serve a cancellare tutto il vecchio contenuto del file così da essere sicuri che ci sarà solo il nuovo

                System.out.println("La prima riga è stata aggiornata con successo.");
            } catch (IOException e) {
                e.printStackTrace();
            }
        Platform.exit();

        }
    }


