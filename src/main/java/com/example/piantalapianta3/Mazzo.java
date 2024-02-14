package com.example.piantalapianta3;

import java.util.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Mazzo {
    private List<Carta> carte;
    public Mazzo() {
        carte = new ArrayList<>();
        aggiungiCarte();
        mescolaMazzo();
        stampaMazzo();
    }
    private void aggiungiCarte() {
        // Aggiungi le carte con le rispettive quantità
        aggiungiCarte(14,TipoCarta.ACQUA);
        aggiungiCarte(10,TipoCarta.LUCE);
        aggiungiCarte(5, TipoCarta.CESOIE);
        aggiungiCarte(5, TipoCarta.CASSA);
        aggiungiCarte(6, TipoCarta.FERTILIZZANTE);
        aggiungiCarte(6, TipoCarta.SEME);
        aggiungiCarte(6, TipoCarta.PALA);
       // aggiungiCarte(4,TipoCarta.IMPREVISTO1);
       // aggiungiCarte(3,TipoCarta.IMPREVISTO2);
        // Aggiungi altre carte con le rispettive quantità
        // Aggiungi le carte "Imprevisto" con proprietà specifiche
    }

    public void aggiungiCarte(int quantita, TipoCarta tipo) {
        for (int i = 0; i < quantita; i++) {
            carte.add(new Carta(tipo));
        }
    }

    // Metodo per mescolare il mazzo
    public void mescolaMazzo() {
        Collections.shuffle(carte);
    }

    // Metodo per pescare una carta dal mazzo
    public Carta pesca() {
        if (carte.isEmpty()) {
            System.out.println("Il mazzo è vuoto.");
            return null; // Restituisci null se il mazzo è vuoto
        }
        return carte.remove(0);
    }
    // Metodo per stampare il contenuto del mazzo
    public void stampaMazzo() {
        System.out.println("Contenuto del mazzo:");
        for (Carta carta : carte) {
            System.out.println(carta.getTipo()+ " - Percorso immagine: " + carta.getUrlImmagine());
        }
    }
}
