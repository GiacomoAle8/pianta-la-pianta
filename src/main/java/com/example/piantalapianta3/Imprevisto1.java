package com.example.piantalapianta3;

public class Imprevisto1 implements Imprevisto {
    @Override
    public void usaCartaImprevisto(Giocatore giocatore) {
        // Implementa le azioni specifiche di Imprevisto1
        System.out.println(giocatore.getUsername() + " ha incontrato un imprevisto 1!");
    }
}