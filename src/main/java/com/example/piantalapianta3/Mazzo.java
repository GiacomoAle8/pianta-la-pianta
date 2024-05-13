package com.example.piantalapianta3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
import javafx.scene.image.ImageView;

public class Mazzo {
    private Stack<Carta> mazzo;
    private Stack <Imprevisto> imprevisti;
    public  Stack<Carta> carteScartate;



    public static boolean mazzoRimescolato = false;

    public Mazzo() {
        mazzo = new Stack<>();
        imprevisti = new Stack<>();
        aggiungiImprevisti();

        aggiungiCarte(14, "ACQUA");
        aggiungiCarte(10, "LUCE");
        aggiungiCarte(5, "CESOIE");
        aggiungiCarte(7, "FERTILIZZANTE");
        aggiungiCarte(5, "SEME");
        aggiungiCarte(5, "CASSA");
        aggiungiCarte(5, "PALA");
        mescolaMazzo();
    }



    private void aggiungiCarte(int cicli, String nome) {
        for (int i = 0; i < cicli; i++) {
            Carta carta = new Carta(nome);
            this.mazzo.push(carta);
        }
    }

    private void aggiungiImprevisti() {
        aggiungiCarteImprevisto(7, "JOLLY");
        aggiungiCarteImprevisto(4,"MEGABOOST");
        aggiungiCarteImprevisto(10,"CAMBIACARTE");

    }

    private void aggiungiCarteImprevisto(int quantita, String nome) {
        for (int i = 0; i < quantita; i++) {
            Imprevisto imprevisto = new Imprevisto(nome);
            this.imprevisti.push(imprevisto);
            this.mazzo.push(imprevisto);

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
  //  public Stack<Carta> getCarteScartate() {
  //      return carteScartate;
  //  }

    public void setCarteScartate(Stack<Carta> nuoveCarteScartate){
        this.carteScartate = nuoveCarteScartate;
        // Stampa la Stack utilizzando System.out.print
        System.out.print("Contenuto della Stack: ");
        for (Carta element : carteScartate) {
            System.out.print(element.getId() + " --- ");
        }
        System.out.println(); // Aggiungi una nuova riga alla fine

    }



}
