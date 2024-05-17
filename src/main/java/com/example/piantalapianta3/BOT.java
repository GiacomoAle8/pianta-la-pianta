package com.example.piantalapianta3;
import javafx.scene.control.Button;

public class BOT extends Partecipante {
    public BOT(String username) {
        super(username);
    }

    public void pescaCarta(Button buttonPesca) {
        // Simula la pressione del pulsante "Pesca"
        buttonPesca.fire();
    }

    public void giocaCarta(Button buttonGiocare){
        buttonGiocare.fire();
    }

    public void scartaCarta(Button buttonScartare){
        buttonScartare.fire();
    }
    //public void giocaBot(ImageView pos1,ImageView pos2, ImageView pos3){}

}