package com.example.piantalapianta3;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
public class CartaInvisibile {

    private String id;
    private ImageView imageView;

    public CartaInvisibile(String nome) {
        this.id = nome;
        this.imageView = new ImageView(determinaPercorsoImmagineInvisibile(nome));
    }

    public String getId() {

        return this.id;
    }

    public ImageView getImageView() {
        return this.imageView;
    }
    private String determinaPercorsoImmagineInvisibile(String nomeCarta) {
        switch (nomeCarta) {
            case "ACQUA":
                return Risorse.PERCORSO_IMMAGINE_ACQUA_INVISIBILE;
            case "LUCE":
                return Risorse.PERCORSO_IMMAGINE_LUCE_INVISIBILE;
            case "PALA":
                return Risorse.PERCORSO_IMMAGINE_PALA_INVISIBILE;
            case "CESOIE":
                return Risorse.PERCORSO_IMMAGINE_CESOIE_INVISIBILE;
            case "SEME":
                return Risorse.PERCORSO_IMMAGINE_SEME_INVISIBILE;
            case "FERTILIZZANTE":
                return Risorse.PERCORSO_IMMAGINE_FERTILIZZANTE_INVISIBILE;
            case "CASSA":
                return Risorse.PERCORSO_IMMAGINE_CASSA_INVISIBILE;
            default:
                return null;
        }
    }
}
