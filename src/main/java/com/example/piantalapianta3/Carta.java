package com.example.piantalapianta3;

public class Carta {
    private TipoCarta tipo; // Tipo della carta (acqua, seme, luce, ecc.)
    private Imprevisto imprevisto;
    public Carta(TipoCarta tipo) {
        this.tipo = tipo;
     //   this.imprevisto=creaImprevisto();

    }
    /**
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
    } */
    public TipoCarta getTipo() {
        return tipo;
    }
    public void usaCarta(Giocatore giocatore) {
        if (imprevisto != null) {
            imprevisto.usaCartaImprevisto(giocatore);
        } else {
            usaCartaNormale(giocatore);
        }
    }

    private void usaCartaNormale(Giocatore giocatore) {
        System.out.println(giocatore.getUsername() + " usa la carta " + tipo);

        // Esegui le azioni specifiche della carta normale
        // Inserisci la TIPOcarta (non l'oggetto Carta) nel giardino del giocatore
        giocatore.getGiardino().inserisciCarta(tipo);
    }

    public String getUrlImmagine() {
        String imagePath = tipo.getImagePath();
        System.out.println("Tipo di carta: " + tipo + ", Percorso immagine: " + imagePath);
        return imagePath;
    }


    // Altri metodi della classe, se necessario
}