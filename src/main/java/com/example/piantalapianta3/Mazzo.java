package com.example.piantalapianta3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
import javafx.scene.image.ImageView;

public class Mazzo {
    private Stack<Carta> mazzo;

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
        Collections.shuffle(mazzo);
    }

    public Carta pesca() {
        if (mazzo.isEmpty()) {
            System.out.println("Il mazzo è vuoto.");
            return null;
        }
        return mazzo.pop();
    }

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
