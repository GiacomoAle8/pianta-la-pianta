package com.example.piantalapianta3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class codice_prova {




    public static void main(String[] args) {
        codice_prova_2.popolaListaGiocatori();
        List<Partecipante> listaGiocatoriCampoGioco = codice_prova_2.getlistaGiocatoriP();
        System.out.println("elementi nella lista: " + listaGiocatoriCampoGioco.size());
        for (Partecipante elemento : listaGiocatoriCampoGioco) {
            System.out.println(elemento);
        }

    }
}
