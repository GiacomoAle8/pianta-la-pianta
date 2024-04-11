package com.example.piantalapianta3;


import javafx.scene.image.ImageView;

public class Carta {
    private String id;
    private ImageView imageView;
    private boolean selezionata; // Aggiungi una proprietà per indicare se la carta è selezionata o meno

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
            default:
                return null;
        }
    }


    public static String determinaNomeCartaDaImmagine(String percorsoImmagine) {
        switch (percorsoImmagine) {
            case Risorse.PERCORSO_IMMAGINE_ACQUA:
                return "ACQUA";
            case Risorse.PERCORSO_IMMAGINE_LUCE:
                return "LUCE";
            case Risorse.PERCORSO_IMMAGINE_PALA:
                return "PALA";
            case Risorse.PERCORSO_IMMAGINE_CESOIE:
                return "CESOIE";
            case Risorse.PERCORSO_IMMAGINE_SEME:
                return "SEME";
            case Risorse.PERCORSO_IMMAGINE_FERTILIZZANTE:
                return "FERTILIZZANTE";
            case Risorse.PERCORSO_IMMAGINE_CASSA:
                return "CASSA";
            default:
                return null;
        }
    }
}
