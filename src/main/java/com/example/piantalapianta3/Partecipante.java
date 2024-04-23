package com.example.piantalapianta3;

public class Partecipante {
    private String username;
    private int partiteVinte;
    private int partiteGiocate;
    public Partecipante(String username){
        this.username = username;
        this.partiteGiocate = 0;
        this.partiteVinte = 0;
    }
    public String getUsername(){
        return username;
    }
    public int getPartiteGiocate() {
        return partiteGiocate;
    }

    public int getPartiteVinte() {
        return partiteVinte;
    }
    public void setUsername(String username) {this.username = username;}
}
