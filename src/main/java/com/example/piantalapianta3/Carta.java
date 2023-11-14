package com.example.piantalapianta3;

public class Carta {
    private TipoCarta tipo; // Tipo della carta (acqua, seme, luce, ecc.)
    private Imprevisto imprevisto;
    public Carta(TipoCarta tipo) {
        this.tipo = tipo;
        this.imprevisto=creaImprevisto();
    }
    private Imprevisto creaImprevisto() {
        switch (tipo) {
            case IMPREVISTO1:
                return new Imprevisto1();
            case IMPREVISTO2:
                return new Imprevisto2();
            // Aggiungi altri casi per gli altri imprevisti
            default:
                return null; // Se la carta non è un imprevisto
        }
    }
    public TipoCarta getTipo() {
        return tipo;
    }
    public void usaCarta() {
        if (imprevisto != null) {
            imprevisto.usaCartaImprevisto();
        } else {
            usaCartaNormale();
        }
    }

    private void usaCartaNormale() {
        switch (tipo) {
            case ACQUA:
                System.out.println("Usa la carta Acqua");
                break;
            case LUCE:
                System.out.println("Usa la carta Luce");
                break;
            case SEME:
                System.out.println("Usa la carta Seme");
                break;
            // Aggiungi altri casi per le carte non imprevisto
            default:
                System.out.println("Questa carta non ha un'azione specifica.");
        }
    }

// Altri metodi possono essere aggiunti a questa classe per gestire le azioni delle carte.
}

