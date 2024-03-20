/*package com.example.piantalapianta3;



import java.util.ArrayList;
import java.util.List;
public class Partita {
    public  List<Giocatore> giocatori;
    public Mazzo mazzo;
    private int turnoCorrente;


    public Partita(List<Giocatore> giocatori, Mazzo mazzo) {
        this.giocatori = giocatori;
        this.mazzo = mazzo;
        this.turnoCorrente = 0; // Parti dal primo giocatore


        public void eseguiTurno() {
            Giocatore giocatoreCorrente = giocatori.get(turnoCorrente);
            // Permetti al giocatore corrente di giocare o scartare una carta
            giocatoreCorrente.giocaTurno();

            // Passa al giocatore successivo
            turnoCorrente = (turnoCorrente + 1) % giocatori.size();
        }

        // Altri metodi per gestire lo stato del gioco, ad esempio per controllare la fine del gioco
    }
}













    /*private List<Giocatore> giocatori;

    public Partita() {
        this.giocatori = new ArrayList<>();
    }

    public List<Giocatore> getGiocatori() {
        return giocatori;
    }


    public boolean verificaVittoria() {
        // Verifica se almeno un giocatore ha vinto
        for (Giocatore giocatore : giocatori) {
             {
                return true;
            }
        }
        return false;
    }

    public void resettaPartita(){
        //Resettare la lista dei giocatori prima di ogni nuova partita
        giocatori.clear();
    }

    public void giocaPartita() {
        // Simulazione di una partita
        // Puoi implementare la logica del gioco qui
        // ...

        // Verifica se c'è una vittoria
        if (verificaVittoria()) {
            System.out.println("La partita è stata vinta!");
        } else {
            System.out.println("La partita è finita senza vincitori.");
        }

        // Resettare la partita per prepararsi alla prossima
        resettaPartita();
    }
    */

//}



