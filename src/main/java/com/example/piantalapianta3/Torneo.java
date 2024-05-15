package com.example.piantalapianta3;

import javafx.scene.control.Alert;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Torneo {


    private final String codiceTorneo;
    public final List<Partecipante> giocatori;
    private final List<Partita> partite;
    private int indicePartitaCorrente;
    private int numeroPartiteGiocate;

    public Torneo(String codiceTorneo) {
        this.codiceTorneo = codiceTorneo;
        this.giocatori = new ArrayList<>();
        this.partite = new ArrayList<>();
    }

    public String getCodiceTorneo() {
        return codiceTorneo;
    }

    public void aggiungiGiocatore(Partecipante username) {
        if(giocatori.size()==9){
            mostraMessaggioErrore("Il torneo ha già il numero massimo di giocatori");
        }

        else {
            giocatori.add(username);
        }
    }

    private void mostraMessaggioErrore(String messaggio) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Errore");
        alert.setHeaderText(null);
        alert.setContentText(messaggio);
        alert.showAndWait();
    }

    public void creaPartite() {
        // Numero massimo di giocatori per partita
        int maxGiocatoriPerPartita = 3;

        // Calcolo del numero totale di partite necessarie
        int numPartite = (int) Math.ceil((double) giocatori.size() / maxGiocatoriPerPartita);

        // Creazione delle partite
        for (int i = 0; i < numPartite; i++) {
            // Determinazione degli indici dei giocatori per questa partita
            int startIndex = i * maxGiocatoriPerPartita;
            int endIndex = Math.min(startIndex + maxGiocatoriPerPartita, giocatori.size());

            // Lista dei giocatori per questa partita
            List<Partecipante> giocatoriPartita = giocatori.subList(startIndex, endIndex);

            // Creazione della partita
            Partita partita = new Partita("Partita " + (i + 1), giocatoriPartita);

            // Aggiunta della partita alla lista delle partite del torneo
            partite.add(partita);
        }
    }

    // Metodo per giocare la partita corrente nel torneo
 /*   public void giocaPartitaCorrente() {
        Partita partitaCorrente = getPartitaCorrente();
        if (partitaCorrente != null) {
            partitaCorrente.avviaPartita();
            if (partitaCorrente.isPartitaFinita()) {
                // Aggiorna i punteggi o le statistiche dei giocatori
                // e passa alla prossima partita
                avanzarePartitaCorrente();
            }
        } else {
            // Nessuna partita corrente disponibile
        }
    }*/

    private Partita getPartitaCorrente() {
        // Controlla se l'indice della partita corrente è valido
        if (indicePartitaCorrente >= 0 && indicePartitaCorrente < partite.size()) {
            // Restituisci la partita corrispondente all'indice corrente
            return partite.get(indicePartitaCorrente);
        } else {
            // Non ci sono partite correnti disponibili
            return null;
        }
    }

    private void avanzarePartitaCorrente() {
        // Incrementa l'indice della partita corrente
        indicePartitaCorrente++;

        // Verifica se il torneo è finito dopo aver incrementato l'indice
        if (indicePartitaCorrente >= partite.size()) {
            // Il torneo è finito
            return;
        }
        // Recupera la prossima partita da giocare
        Partita prossimaPartita = partite.get(indicePartitaCorrente);

        // Eventualmente, puoi fare altre operazioni come mostrare informazioni sulla prossima partita
        System.out.println("Prossima partita: " + prossimaPartita.getNome());
    }


    public boolean isTorneoFinito() {
        // Il torneo è finito se l'indice della partita corrente è maggiore o uguale al numero totale di partite
        return indicePartitaCorrente == partite.size();
    }



}






























/*public void avviaTorneo() {
        // Assicurati che le partite siano state create
        if (partite.isEmpty()) {
            System.out.println("Non ci sono partite nel torneo. Crea le partite prima di avviare il torneo.");
            return;
        }

        // Avvia il torneo giocando le partite una alla volta
        for (Partita partita : partite) {
            System.out.println("Inizio partita: " + partita.getNome());
            partita.avviaPartita();
            while (!partita.isPartitaFinita()) {
                partita.giocaTurno();
            }
            System.out.println("Fine partita: " + partita.getNome());
            numeroPartiteGiocate++;
        }
    }*/
