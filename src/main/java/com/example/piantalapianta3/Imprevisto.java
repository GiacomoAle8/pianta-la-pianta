package com.example.piantalapianta3;

import javafx.scene.image.ImageView;

public class Imprevisto extends Carta {

    public Imprevisto(String nome) {
        super(nome);
        this.isImprevisto= true;
    }
    // Metodo per verificare se è un imprevisto
    // Metodo per verificare se è un imprevisto
    public boolean isImprevisto() {
        return isImprevisto;
    }
}
