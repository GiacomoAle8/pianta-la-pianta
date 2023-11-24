package com.example.piantalapianta3;

public class Imprevisto2 implements Imprevisto {
    @Override
    public void usaCartaImprevisto(Giocatore giocatore) {
        // Implementa le azioni specifiche di Imprevisto2
        System.out.println(giocatore.getUsername() + " ha incontrato un imprevisto 2!");
    }
}

