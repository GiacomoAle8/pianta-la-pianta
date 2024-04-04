package com.example.piantalapianta3;

import javafx.stage.Stage;

import java.util.List;
import java.io.Serializable;

public class Giocatore implements Serializable {
    //private Stage primaryStage;
   // primaryStage.setFullScreen(true);

    private static final long serialVersionUID = 1L;
    private int partiteGiocate;
    private int partiteVinte;
    private int torneiVinti;
    private String username;

    public Giocatore(String username) {
        this.username = username;
    }

    public void incrementaPartiteGiocate() {
        this.partiteGiocate++;
    }

    public void incrementaPartiteVinte() {

        partiteVinte++;
    }

    public void incrementaTorneiVinti() {
        torneiVinti++;
    }

    public String getUsername() {
        return username;
    }


    public int getPartiteGiocate() {
        return partiteGiocate;
    }

    public void giocaTurno() {

    }


    // Altri metodi della classe, se necessario
}