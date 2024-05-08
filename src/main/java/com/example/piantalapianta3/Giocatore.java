package com.example.piantalapianta3;

import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;
import java.util.List;


public class Giocatore  extends Partecipante {
    //private Stage primaryStage;
   // primaryStage.setFullScreen(true);


    private int partiteGiocate;

    private int partitePerse;
    private int partiteVinte;
    private int TVinte;
    private int TGiocate;
    private String username;

    private static final String FILE_GIOCATORI = "giocatori.txt";

   public Giocatore()    {
       super("Giocatore");
       this.partiteGiocate = 0;
       this.partiteVinte = 0;
       this.partitePerse = 0;

    }
    public Giocatore(String username){
       super(username);
       this.username = username;
        this.partiteGiocate = 0;
        this.partiteVinte = 0;
        this.partitePerse = 0;
    }
    public Giocatore(String username,int partiteVinte,int partiteGiocate){
       super(username);
       this.username = username;
       this.partiteVinte = partiteVinte;
       this.partiteGiocate = partiteGiocate;
    }

    public Giocatore(String s, int i, int i1, int i2, int i3) {
        super(s);
        this.username = s;
        this.partiteGiocate = i;
        this.partiteVinte = i1;
        this.TGiocate = i2;
        this.TVinte = i3;
    }


    public int getPartiteGiocate() {
        return partiteGiocate;
    }
    public void setPartiteGiocate(int numeroPartiteGiocate){
       partiteGiocate = numeroPartiteGiocate;
   }
   public void setPartiteVinte(int partiteVinte){
       this.partiteVinte = partiteVinte;
   }

    public int getPartiteVinte() {
        return partiteVinte;
    }




    public int getTVinte() {
        return TVinte;
    }

    public void setTVinte(int TVinte) {
        this.TVinte = TVinte;
    }

    public int getTorneiGiocati(){return TGiocate;}

    public int getTorneiVinti(){return TVinte;}

    public String toCSVFormat() {
        return username + "," + partiteGiocate + "," +partiteVinte  + "," + TGiocate + "," + TVinte;
    }








/*
    public void giocaTurno() {

    }

    public void aggiornaDatiGiocatore(String username, int partiteGiocate, int partiteVinte, int partitePerse) {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_GIOCATORI))) {
            List<String> lines = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith(username + ":")) {
                    // Trovato il giocatore nel file, aggiorna i suoi dati
                    String[] parts = line.split(":");
                    int partiteGiocatePrecedenti = Integer.parseInt(parts[1].split(",")[0]);
                    int partiteVintePrecedenti = Integer.parseInt(parts[1].split(",")[1]);
                    int partitePersePrecedenti = Integer.parseInt(parts[1].split(",")[2]);

                    partiteGiocate += partiteGiocatePrecedenti;
                    partiteVinte += partiteVintePrecedenti;
                    partitePerse += partitePersePrecedenti;

                    line = username + ":" + partiteGiocate + "," + partiteVinte + "," + partitePerse;
                }
                lines.add(line);
            }

            // Sovrascrivi il file con i dati aggiornati
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_GIOCATORI))) {
                for (String updatedLine : lines) {
                    writer.write(updatedLine);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            mostraAlertErrore("Errore di aggiornamento", "Si è verificato un errore durante l'aggiornamento dei dati del giocatore.");
        }

    }

    private void mostraAlertErrore(String titolo, String messaggio) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titolo);
        alert.setHeaderText(null);
        alert.setContentText(messaggio);
        alert.showAndWait();
    }


    // Altri metodi della classe, se necessario
*/}