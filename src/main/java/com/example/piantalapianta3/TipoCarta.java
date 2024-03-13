package com.example.piantalapianta3;

 import javafx.scene.image.Image;

public enum TipoCarta {
    PALA(new Image("pala_carta_finita.png")),
    SEME(new Image("seme_carta_finita.png")),
    ACQUA(new Image("acqua_carta_finita.png")),
    LUCE(new Image("luce_carta_finita.png")),
    FERTILIZZANTE(new Image("fertilizzante_carta_finita.png")),
    CASSA(new Image("cassa_carta_finita.png")),
    CESOIE(new Image("cesoie_carta_finita.png"));

    private final Image image;

    TipoCarta(Image image) {
        this.image = image;
    }

    public Image getImage() {
        return image;
    }
}

