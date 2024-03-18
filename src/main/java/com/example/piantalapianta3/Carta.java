package com.example.piantalapianta3;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Carta {
    private String id;
    private ImageView imageView;

    public Carta(String nome) {
        this.id = nome;
        this.imageView = new ImageView(determinaPercorsoImmagine(nome));
    }

    public String getId() {
        return this.id;
    }

    public ImageView getImageView() {
        return this.imageView;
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
            case "CASSA":
                return Risorse.PERCORSO_IMMAGINE_CASSA;
            default:
                return null;
        }
    }

    public void usaCarta(Giocatore giocatore) {
        // Implementa la logica per l'uso della carta
    }
}
