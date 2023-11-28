package com.example.piantalapianta3;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


public class CampoGioco {

    public ImageView imageView;

    Image buttonPressed = new Image("C:/progetto_programmazione/src/main/resources/foto_acqua1.jpg");

    public void mousePressed(){
        imageView.setImage(buttonPressed);
        System.out.println("Carta giocata!!");

    }
}
