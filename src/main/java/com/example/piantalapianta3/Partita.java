package com.example.piantalapianta3;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class Partita {
    private String nome;
    private List<Partecipante> partecipanti;
    private int turnoCorrente;
    private boolean partitaFinita;


    public Partita(String nome, List <Partecipante> partecipanti) {
        this.nome = nome;
        this.partecipanti = partecipanti;
        this.turnoCorrente = 0;
        this.partitaFinita = false;
    }

    public String getNome() {
        return nome;
    }

    public List<Partecipante> getPartecipanti() {
        return partecipanti;
    }

    public void aggiungiPartecipante(Partecipante partecipante) {
        partecipanti.add(partecipante);
    }

    public void giocaTurno() {
        // Implementa la logica per giocare un turno della partita
    }

    public boolean isPartitaFinita() {
        // Implementa la logica per determinare se la partita è finita
        // Ritorna true se la partita è finita, altrimenti false
        return partitaFinita;
    }
}



/*String codice = codiceField.getText();
                codicePartitaGenerato = gestioneGiocatoriController.getCodicePartitaGenerato();
                // Controllo se il codice inserito è corretto
                if (!codice.equals(codicePartitaGenerato)) {
                    mostraAlertErrore("Codice errato", "Inserisci un codice valido.");
                    return;*/
