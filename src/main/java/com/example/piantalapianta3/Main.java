package com.example.piantalapianta3;

import javafx.application.Application;
public class Main {
    public static void main(String[] args) {
        // Creazione di un mazzo di carte
        Mazzo mazzo = new Mazzo();
        mazzo.mescolaMazzo();

        // Esempio di pesca e stampa di una carta
    /*    for (int i = 0; i < 80; i++) {
            Carta cartaPescata = mazzo.pesca();
            if (cartaPescata != null) {
                System.out.println("Hai pescato una carta: Tipo = " + cartaPescata.getTipo());
            } else {
                break;
            }
        }*/
    }

    // Metodo per stampare il contenuto del mazzo

}
