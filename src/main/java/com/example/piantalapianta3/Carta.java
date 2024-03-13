package com.example.piantalapianta3;

import javafx.scene.image.Image;

 import javafx.scene.image.ImageView;

public class Carta {
    private String id;

    public Carta(String nome) {
        this.id = nome;
    }

    public String getId() {
        return this.id;
    }

    public void usaCarta(Giocatore giocatore) {
        // Implementa la logica per l'uso della carta se si seleziona gioca o scarti
    }


    // Altri metodi della classe, se necessario
}
