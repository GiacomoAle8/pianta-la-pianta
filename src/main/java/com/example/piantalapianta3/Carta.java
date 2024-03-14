package com.example.piantalapianta3;

import javafx.scene.image.Image;

 import javafx.scene.image.ImageView;

public class Carta {
    private String id;
    private String percorsoImmagine;

    public Carta(String nome,String percorsoImmagine) {
        this.id = nome;
        this.percorsoImmagine = determinaPercorsoImmagine(nome);
    }

    public String getId() {
        return this.id;
    }

    private String determinaPercorsoImmagine(String nomeCarta) {
        switch (nomeCarta) {
            case "ACQUA":
                return Risorse.PERCORSO_IMMAGINE_ACQUA;
            case "LUCE":
                return Risorse.PERCORSO_IMMAGINE_LUCE;
            case "PALA":
                return Risorse.PERCORSO_IMMAGINE_PALA;
            case "CESOIE":
                return Risorse.PERCORSO_IMMAGINE_CESOIE;
            case "SEME":
                return Risorse.PERCORSO_IMMAGINE_SEME;
            case "FERTILIZZANTE":
                return Risorse.PERCORSO_IMMAGINE_FERTILIZZANTE;
            case "Cassa":
                return Risorse.PERCORSO_IMMAGINE_CASSA;
            default:
                return null; // Gestione dell'errore nel caso in cui il nome della carta non corrisponda a nessun percorso
        }
    }



    public void usaCarta(Giocatore giocatore) {
        // Implementa la logica per l'uso della carta se si seleziona gioca o scarti
    }


    // Altri metodi della classe, se necessario
}
