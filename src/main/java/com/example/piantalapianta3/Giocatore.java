package com.example.piantalapianta3;

import java.util.List;

public class Giocatore {
    private int partiteGiocate;
    private int partiteVinte;
    private int torneiVinti;
    private String username;
    private Giardino giardino;

    public Giocatore(String username) {
        this.username = username;
        this.giardino = new Giardino();
    }

    public void incrementaPartiteGiocate() {
        partiteGiocate++;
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

    public Giardino getGiardino() {
        return giardino;
    }

    // Altri metodi della classe, se necessario
}
