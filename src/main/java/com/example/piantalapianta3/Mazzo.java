package com.example.piantalapianta3;

import java.util.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Mazzo {
    private List<Carta> mazzo;
    public Mazzo() {
        mazzo = new LinkedList<Carta>();
        aggiungiCarte(14, "ACQUA", "percorso_immagine_acqua");
        aggiungiCarte(10, "LUCE", "percorso_immagine_luce");
        aggiungiCarte(5, "CESOIE", "percorso_immagine_cesoie");
        aggiungiCarte(6, "FERTILIZZANTE", "percorso_immagine_fertilizzante");
        aggiungiCarte(6, "SEME", "percorso_immagine_seme");
        aggiungiCarte(6, "CARTA", "percorso_immagine_carta");
        aggiungiCarte(6, "PALA", "percorso_immagine_pala");
        // aggiungiCarte(5, "JOLLY");
        mescolaMazzo();
    }

    public void aggiungiCarte(int cicli, String nome, String percorsoImmagine) {
        for (int i = 0; i < cicli; i++) {
            Carta carta=new Carta(nome, percorsoImmagine);
            mazzo.add(carta);
        }
    }
    //kkkk

    // Metodo per mescolare il mazzo
    public void mescolaMazzo() {
        Collections.shuffle(mazzo);
    }

    // Metodo per pescare una carta dal mazzo
    public Carta pesca() {
        if (mazzo.isEmpty()) {
            System.out.println("Il mazzo è vuoto.");
            return null; // Restituisci null se il mazzo è vuoto
        }
        return mazzo.remove(mazzo.size() - 1); // Preleva l'ultima carta
    }

    // Metodo per stampare il contenuto del mazzo
   /* public void stampaMazzo() {
        System.out.println("Contenuto del mazzo:");
        for (Carta carta : mazzo) {
            System.out.println(carta.getTipo()+ " - Percorso immagine: " + carta.getUrlImmagine());
        }
    } */
}
