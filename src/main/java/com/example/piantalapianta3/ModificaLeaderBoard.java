package com.example.piantalapianta3;


import javafx.fxml.FXML;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class ModificaLeaderBoard {


    public void aggiungiGiocatoreLeaderBoard(String giocatore) throws IOException {
        File file = new File("LeaderBoardFile.csv");
        FileWriter scrivo = new FileWriter(file, true);
        ArrayList<Giocatore> giocatoriFile = new ArrayList<Giocatore>();
        boolean presente = false;

        if (!(giocatore.substring(0, 3).equalsIgnoreCase("bot"))) {
            Scanner scan = new Scanner(file);

            while (scan.hasNextLine()) {
                String riga = scan.nextLine();
                String[] str = riga.split(",");
                if (str.length >= 5) {
                    giocatoriFile.add(new Giocatore(str[0], Integer.parseInt(str[1]), Integer.parseInt(str[2]), Integer.parseInt(str[3]), Integer.parseInt(str[4])));
                    if (str[0].equalsIgnoreCase(giocatore)) {
                        presente = true;
                    }
                }
            }
            if (!presente)
                scrivo.append(giocatore + "," + 0 + "," + 0 + "," + 0 + "," + 0 + "\n");


        }
        scrivo.close();
    }


    // Al momento dell'aggiornamento dei dati dei giocatori
    public void aggiornaDatiGiocatori(List<Partecipante> giocatoriAggiornati) {
        // Carica i dati attuali della leaderboard dal file
        List<Giocatore> giocatoriCorrenti = caricaLeaderBoardDaFile();

        for (Partecipante partecipante : giocatoriAggiornati) {
            if (partecipante instanceof Giocatore) {
                Giocatore giocatoreAggiornato = (Giocatore) partecipante;
                for (Giocatore g : giocatoriCorrenti) {
                    if (g.getUsername().equalsIgnoreCase(giocatoreAggiornato.getUsername())) {
                        //Il giocatore è gia presente nella leaderBoard, quindi aggiornami le partite giocate
                        g.setPartiteGiocate(g.getPartiteGiocate() + 1);
                        break;
                    }
                }
            }
        }

        // Aggiorna il file
        aggiornaLeaderBoardSuFile(giocatoriCorrenti);

    }

    public void aggiornaDatiVincitore(String nomeVincente){
        List<Giocatore> giocatoriCorrenti = caricaLeaderBoardDaFile();
        for (Giocatore giocatore : giocatoriCorrenti){
            if (giocatore.getUsername().equalsIgnoreCase(nomeVincente)) {
                giocatore.setPartiteVinte(giocatore.getPartiteVinte()+1);
                break;
            }
        }
        aggiornaLeaderBoardSuFile(giocatoriCorrenti);

    }
    public void aggiornaDatiVincitoreTorneo(String nomeVincente){
        List<Giocatore> giocatoriCorrenti = caricaLeaderBoardDaFile();
        for (Giocatore giocatore : giocatoriCorrenti){
            if (giocatore.getUsername().equalsIgnoreCase(nomeVincente)) {
                giocatore.setTorneiVinti(giocatore.getTorneiVinti()+1);
                break;
            }
        }
        aggiornaLeaderBoardSuFile(giocatoriCorrenti);

    }

    // Metodo per caricare i dati della leaderboard da file
    public List<Giocatore> caricaLeaderBoardDaFile() {
        List<Giocatore> giocatoriCorrenti = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File("LeaderBoardFile.csv"))) {
            while (scanner.hasNextLine()) {
                String riga = scanner.nextLine();
                String[] str = riga.split(",");
                if (str.length >= 5) {
                    giocatoriCorrenti.add(new Giocatore(str[0], Integer.parseInt(str[1]), Integer.parseInt(str[2]), Integer.parseInt(str[3]), Integer.parseInt(str[4])));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.print("File non trovato");
        }
        return giocatoriCorrenti;
    }

    // Metodo per aggiornare i dati della leaderboard su file
    private void aggiornaLeaderBoardSuFile(List<Giocatore> giocatori) {
        try (FileWriter writer = new FileWriter("LeaderBoardFile.csv")) {
            for (Giocatore giocatore : giocatori) {

                writer.write(giocatore.toCSVFormat() + "\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}