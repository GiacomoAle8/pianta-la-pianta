package com.example.piantalapianta3;

import java.util.ArrayList;
import java.util.List;

public class Mano {
    private List<Carta> carteInMano;

    public Mano() {
        this.carteInMano = new ArrayList<>();
    }

    public List<Carta> getCarteInMano() {
        return carteInMano;
    }

    public void aggiungiCarta(Carta carta) {
        carteInMano.add(carta);
    }

    public void rimuoviCarta(Carta carta) {
        carteInMano.remove(carta);
    }

    public List<Carta> getCarte() {
        return carteInMano;
    }

    // Altri metodi della classe, se necessario
}
