package com.example.piantalapianta3;

import com.example.piantalapianta3.TipoCarta;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Giardino {
    private Map<Integer, List<TipoCarta>> stepGiardino;
    private int stepCorrente;

    private static final int Numero_Step = 4;

    Giardino() {
        // Inizializzazione del giardino vuoto
        this.stepGiardino = new HashMap<>();
        this.stepCorrente = 1;
        inizializzaStepGiardino();
    }

    public Giardino creaGiardinoVuoto() {
        return new Giardino();
    }

    private void inizializzaStepGiardino() {
        for (int i = 1; i <= Numero_Step; i++) {
            stepGiardino.put(i, new ArrayList<>());
        }

        stepGiardino.get(1).add(TipoCarta.PALA);
        stepGiardino.get(1).add(TipoCarta.SEME);
        stepGiardino.get(1).add(TipoCarta.ACQUA);

        stepGiardino.get(2).add(TipoCarta.LUCE);
        stepGiardino.get(2).add(TipoCarta.ACQUA);

        stepGiardino.get(3).add(TipoCarta.FERTILIZZANTE);
        stepGiardino.get(3).add(TipoCarta.LUCE);
        stepGiardino.get(3).add(TipoCarta.ACQUA);

        stepGiardino.get(4).add(TipoCarta.CASSA);
        stepGiardino.get(4).add(TipoCarta.CESOIE);
    }

    public boolean inserisciCarta(TipoCarta carta) {
        List<TipoCarta> cartePerLoStepCorrente = stepGiardino.get(stepCorrente);

        if (cartePerLoStepCorrente != null && cartePerLoStepCorrente.contains(carta)) {
            // Rimuovi la carta dallo step corrente
            cartePerLoStepCorrente.remove(carta);

            // Se tutte le carte dello step corrente sono state inserite, passa allo step successivo
            if (cartePerLoStepCorrente.isEmpty()) {
                passaAlloStepSuccessivo();
            }

            // Restituisci true indicando che la carta è stata inserita con successo
            return true;
        } else {
            // Restituisci false se la carta non è nel giardino o se non è l'ordine corretto
            return false;
        }
    }

    private void passaAlloStepSuccessivo() {
        if (stepCorrente < Numero_Step) {
            stepCorrente++;
        }
    }

    public boolean haVinto() {
        // Il giocatore ha vinto se ha completato tutti gli step del giardino
        return stepCorrente > 4;
    }

    // Altri metodi della classe, se necessario
}
