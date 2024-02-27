package com.example.piantalapianta3;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class SharedData {

    private static SharedData instance;
    private String codiceGenerato;
    private Map<String, Giocatore> giocatori = new HashMap<>();

    private SharedData() {
    }

    public static synchronized SharedData getInstance() {
        if (instance == null) {
            instance = new SharedData();
        }
        return instance;
    }

    public String getCodiceGenerato() {
        return codiceGenerato;
    }

    public void setCodiceGenerato(String codiceGenerato) {
        this.codiceGenerato = codiceGenerato;
    }

    public void aggiungiGiocatore(String username) {
        if (!giocatori.containsKey(username)) {
            Giocatore nuovoGiocatore = new Giocatore(username);
            giocatori.put(username, nuovoGiocatore);
            salvaGiocatoriSuFile();
            System.out.println("Giocatore aggiunto: " + username);
        } else {
            System.out.println("Il giocatore " + username + " è già presente.");
        }
    }

    public Map<String, Giocatore> getGiocatori() {
        return giocatori;
    }

    private void salvaGiocatoriSuFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("giocatori.txt"))) {
            oos.writeObject(giocatori);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void caricaGiocatoriDaFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("giocatori.txt"))) {
            giocatori = (Map<String, Giocatore>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("File dei giocatori non trovato. Verrà creato un nuovo file.");
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
