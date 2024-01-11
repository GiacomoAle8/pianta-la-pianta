package com.example.piantalapianta3;

public class SharedData {

    private static SharedData instance;
    private String codiceGenerato;

    private SharedData(){
    }

    public static synchronized SharedData getInstance(){
        if(instance == null){
            instance=new SharedData();
        }
        return instance;
    }

    public String getCodiceGenerato(){
        return codiceGenerato;
    }
    public void setCodiceGenerato(String codiceGenerato){
        this.codiceGenerato=codiceGenerato;
    }
}
