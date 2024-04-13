package com.example.piantalapianta3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
import javafx.scene.image.ImageView;

public class Mazzo {
    private Stack<Carta> mazzo;
    public  Stack<Carta> carteScartate;

    public static boolean mazzoRimescolato = false;

    public Mazzo() {
        mazzo = new Stack<>();
        aggiungiCarte(14, "ACQUA");
        aggiungiCarte(10, "LUCE");
        aggiungiCarte(5, "CESOIE");
        aggiungiCarte(6, "FERTILIZZANTE");
        aggiungiCarte(6, "SEME");
        aggiungiCarte(6, "CASSA");
        aggiungiCarte(6, "PALA");
        mescolaMazzo();
    }

    private void aggiungiCarte(int cicli, String nome) {
        for (int i = 0; i < cicli; i++) {
            Carta carta = new Carta(nome);
            this.mazzo.push(carta);
        }
    }

    public void mescolaMazzo() {
        // Unisci le carte scartate al mazzo
        // mazzo.addAll(carteScartate);
        // Rimescola il mazzo completo (incluso le carte scartate)
        Collections.shuffle(mazzo);
        // Svuota le carte scartate dopo averle aggiunte al mazzo
        //carteScartate.clear();
    }


    public Carta pesca() {
        if (mazzo.isEmpty()) {
            mazzo.addAll(carteScartate);
            mescolaMazzo();
            mazzoRimescolato = true;
            System.out.println("Il mazzo è vuoto, ora verranno rimescolate le carte scartate.");
        }
        // Pesca e ritorna la prima carta dal mazzo
        return mazzo.pop();
    }

    // Metodo per ottenere la pila delle carte scartate
    public Stack<Carta> getCarteScartate() {
        return carteScartate;
    }

    public void setCarteScartate(Stack<Carta> nuoveCarteScartate){
        this.carteScartate = nuoveCarteScartate;
        // Stampa la Stack utilizzando System.out.print
        System.out.print("Contenuto della Stack: ");
        for (Carta element : carteScartate) {
            System.out.print(element.getId() + " --- ");
        }
        System.out.println(); // Aggiungi una nuova riga alla fine

    }

   /* public Carta pesca() {
        if (mazzo.isEmpty()) {
            System.out.println("Il mazzo è vuoto.");
            return null;
        }
        return mazzo.pop();
    }*/

 /*   public int numeroDiCarte() {
        return mazzo.size();
    }

    public Carta getCarta(int indice) {
        if (indice >= 0 && indice < mazzo.size()) {
            return mazzo.get(indice);
        } else {
            return null;
        }
    }

    public ImageView getImageViewCarta(int indice) {
        Carta carta = getCarta(indice);
        if (carta != null) {
            return carta.getImageView();
        } else {
            return null;
        }
    }*/
}
