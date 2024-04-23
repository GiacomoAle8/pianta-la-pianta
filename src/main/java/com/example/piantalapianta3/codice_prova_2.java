package com.example.piantalapianta3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class codice_prova_2 {
    public static List<Partecipante> listaGiocatoriP = new ArrayList<>();




    public static void popolaListaGiocatori() {

        try (BufferedReader reader = new BufferedReader(new FileReader("PAHYAHO.txt"))) {
            // Salta la prima linea che contiene il codice della partita
            reader.readLine();

            String nomeGiocatore;
            int i = 0;
            while ((nomeGiocatore = reader.readLine()) != null && !nomeGiocatore.isEmpty()) {
                // Creazione dell'oggetto partecipante e aggiunta alla lista
                Partecipante partecipante;
                if (nomeGiocatore.startsWith("Bot")) {
                    partecipante = new BOT(nomeGiocatore);
                } else {
                    partecipante = new Giocatore(nomeGiocatore);
                }
                listaGiocatoriP.add(partecipante);
                System.out.println(listaGiocatoriP.get(i));
                i++;
            }
        } catch (IOException e) {
            System.err.println("Errore durante la lettura del file: " + e.getMessage());
        }
    }


    public static List<Partecipante> getlistaGiocatoriP() {
        return listaGiocatoriP;
    }

}
