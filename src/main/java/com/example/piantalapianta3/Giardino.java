package com.example.piantalapianta3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Giardino {
    private Map<Integer, List<TipoCarta>> stepGiardino;
    private int stepCorrente;

    Giardino() {
        // Inizializzazione del giardino vuoto
        this.stepGiardino = new HashMap<>();
        this.stepCorrente = 1;
    }

    public static Giardino creaGiardinoVuoto(){
        Giardino giardino = new Giardino();
        giardino.inizializzaStepGiardino();
        return giardino;
    }



    private void inizializzaStepGiardino() {

        // Primo step
        List<TipoCarta> primoStep = new ArrayList<>();
        primoStep.add(TipoCarta.PALA);
        primoStep.add(TipoCarta.SEME);
        primoStep.add(TipoCarta.ACQUA);
        stepGiardino.put(1, primoStep);

        // Secondo step
        List<TipoCarta> secondoStep = new ArrayList<>();
        secondoStep.add(TipoCarta.LUCE);
        secondoStep.add(TipoCarta.ACQUA);
        stepGiardino.put(2, secondoStep);

        // Terzo step
        List<TipoCarta> terzoStep = new ArrayList<>();
        terzoStep.add(TipoCarta.FERTILIZZANTE);
        terzoStep.add(TipoCarta.LUCE);
        terzoStep.add(TipoCarta.ACQUA);
        stepGiardino.put(3, terzoStep);

        // Quarto step
        List<TipoCarta> quartoStep = new ArrayList<>();
        quartoStep.add(TipoCarta.CASSA);
        quartoStep.add(TipoCarta.CESOIE);
        stepGiardino.put(4, quartoStep);
    }

    public boolean inserisciCarta(TipoCarta carta) {
        List<TipoCarta> cartePerLoStepCorrente = stepGiardino.get(stepCorrente);

        if (cartePerLoStepCorrente != null && cartePerLoStepCorrente.contains(carta)) {
            // Rimuovi la carta dallo step corrente
            cartePerLoStepCorrente.remove(carta);

            // Se tutte le carte dello step corrente sono state inserite, passa allo step successivo
            if (cartePerLoStepCorrente.isEmpty()) {
                stepCorrente++;
            }

            // Restituisci true indicando che la carta è stata inserita con successo
            return true;
        } else {
            // Restituisci false se la carta non è nel giardino o se non è l'ordine corretto
            return false;
        }
    }

    public boolean haVinto() {
        // Il giocatore ha vinto se ha completato tutti gli step del giardino
        return stepCorrente > 4;
    }

    // Altri metodi della classe, se necessario
}
