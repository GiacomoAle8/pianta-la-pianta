package com.example.piantalapianta3;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Stack;

public class Mazzo {
    private Stack<Carta> mazzo;
    private Stack<Imprevisto> imprevisti;
    public Stack<Carta> carteScartate;
    public static boolean mazzoRimescolato = false;

    public Mazzo() {
        mazzo = new Stack<>();
        imprevisti = new Stack<>();
        aggiungiImprevisti();
        aggiungiCarte(14, "ACQUA");
        aggiungiCarte(10, "LUCE");
        aggiungiCarte(5, "CESOIE");
        aggiungiCarte(6, "FERTILIZZANTE");
        aggiungiCarte(6, "SEME");
        aggiungiCarte(5, "CASSA");
        aggiungiCarte(6, "PALA");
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
        aggiungiCarteImprevisto(5, "MEGABOOST");
        aggiungiCarteImprevisto(6, "CAMBIACARTE");

    }

    private void aggiungiCarteImprevisto(int quantita, String nome) {
        for (int i = 0; i < quantita; i++) {
            Imprevisto imprevisto = new Imprevisto(nome);
            this.imprevisti.push(imprevisto);
            this.mazzo.push(imprevisto);

        }
    }


    public void mescolaMazzo() {
        // Rimescola il mazzo completo (incluso le carte scartate)
        Collections.shuffle(mazzo);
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

    public void setCarteScartate(Stack<Carta> nuoveCarteScartate) {
        this.carteScartate = nuoveCarteScartate;
        // Stampa la Stack utilizzando System.out.print
        System.out.print("Contenuto della Stack: ");
        for (Carta element : carteScartate) {
            System.out.print(element.getId() + " --- ");
        }
        System.out.println();
    }

    public ArrayList<String> getCarteMazzo() {
        ArrayList<String> vettoreMazzo = new ArrayList<>();
        for (Carta carta : mazzo) {
            vettoreMazzo.add(carta.getId());
        }
        return vettoreMazzo;
    }

    public void pulisci() {
        mazzo.clear();
    }

    public void aggiungi(String fileName) {
        try {
            BufferedReader lettura = new BufferedReader(new FileReader(fileName));
            String delims = ",";
            String riga = null;
            int lineNumber = 0;
            while ((riga = lettura.readLine()) != null && lineNumber < 43) {
                lineNumber++;
                if (lineNumber == 43) {
                    String[] elements = riga.split(delims);
                    System.out.print("MAZZO CARICATO: ");
                    for (String element : elements) {
                        System.out.print(element + " -- ");
                        mazzo.push(new Carta(element.trim()));
                    }
                    System.out.println();
                }
            }
            lettura.close();
        } catch (IOException E) {
            E.printStackTrace();
        }
    }
}