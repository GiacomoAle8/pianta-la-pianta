package com.example.piantalapianta3;


import javafx.scene.image.ImageView;


public class Carta {
    public boolean isImprevisto;

    private String id;
    private ImageView imageView;

    public Carta(String nome) {
        this.id = nome;
        this.imageView = new ImageView(determinaPercorsoImmagine(nome));
        this.isImprevisto=false;

    }

    public String getId() {
        return this.id;
    }

    public  ImageView getImageView() {
        return this.imageView;
    }


    private static String determinaPercorsoImmagine(String nomeCarta) {
        // Metodo che determina il percorso dell'immagine in base al nome della carta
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
            case "JOLLY":
                return Risorse.PERCORSO_IMMAGINE_JOLLY;
            case"MEGABOOST":
                return Risorse.PERCORSO_IMMAGINE_MEGABOOST;
            case"CAMBIACARTE":
                return Risorse.PERCORSO_IMMAGINE_CAMBIACARTE;
            case "RETROCARTE":
                return Risorse.PERCORSO_IMMAGINE_RETRO;
            default:
                return null;
        }
    }
    // Metodo per verificare se è un imprevisto
    public boolean isImprevisto() {
        return isImprevisto;
    }
}
