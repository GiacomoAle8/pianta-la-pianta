package com.example.piantalapianta3;

public class Giocatore  extends Partecipante {
    private int partiteGiocate;
    private int partiteVinte;
    private int TVinte;
    private int VittorieTotali;
    private String username;

    public Giocatore() {
        super("Giocatore");
        this.partiteGiocate = 0;
        this.partiteVinte = 0;
    }

    public Giocatore(String username) {
        super(username);
        this.username = username;
        this.partiteGiocate = 0;
        this.partiteVinte = 0;
    }

    public Giocatore(String username, int partiteVinte, int partiteGiocate) {
        super(username);
        this.username = username;
        this.partiteVinte = partiteVinte;
        this.partiteGiocate = partiteGiocate;
    }

    public Giocatore(String s, int i, int i1, int i2, int i3) {
        super(s);
        this.username = s;
        this.partiteGiocate = i;
        this.partiteVinte = i1;
        this.TVinte = i2;
        this.VittorieTotali = i3;
    }
    public int getPartiteGiocate() {
        return partiteGiocate;
    }

    public void setPartiteGiocate(int numeroPartiteGiocate) {
        partiteGiocate = numeroPartiteGiocate;
    }

    public void setPartiteVinte(int partiteVinte) {
        this.partiteVinte = partiteVinte;
    }
    public void setTorneiVinti(int torneiVinti){this.TVinte = torneiVinti;}

    public int getPartiteVinte() {
        return partiteVinte;
    }

    public int getVittorieTotali() {
        return  getPartiteVinte()+getTorneiVinti();
    }
    public void setVittorieTotali(int vittorieTotali){this.VittorieTotali = vittorieTotali;}

    public int getTorneiVinti() {
        return TVinte;
    }

    public String toCSVFormat() {
        return username + "," + partiteGiocate + "," + partiteVinte + "," + TVinte + "," + VittorieTotali;
    }
}