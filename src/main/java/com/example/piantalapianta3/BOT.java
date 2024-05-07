package com.example.piantalapianta3;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;


public class BOT extends Partecipante {
    /*   @FXML
       private ImageView g1_riga1_pos1, g1_riga1_pos2, g1_riga1_pos3, g1_riga2_pos1, g1_riga2_pos2, g1_riga2_pos3,
               g1_riga3_pos1, g1_riga3_pos2, g1_riga4_pos1, g1_riga4_pos2, g1_riga4_pos3, g1_riga5_pos1, g1_riga5_pos2,
               g2_riga1_pos1, g2_riga1_pos2, g2_riga1_pos3,
               g2_riga2_pos1, g2_riga2_pos2, g2_riga2_pos3,
               g2_riga3_pos1, g2_riga3_pos2,
               g2_riga4_pos1, g2_riga4_pos2, g2_riga4_pos3,
               g2_riga5_pos1, g2_riga5_pos2,
               g3_riga1_pos1, g3_riga1_pos2, g3_riga1_pos3,
               g3_riga2_pos1, g3_riga2_pos2, g3_riga2_pos3,
               g3_riga3_pos1, g3_riga3_pos2,
               g3_riga4_pos1, g3_riga4_pos2, g3_riga4_pos3,
               g3_riga5_pos1, g3_riga5_pos2;

       public Button handleButtonInizia;
       public Button buttonPesca;
       public Button buttonScartare;
       public Button buttonGiocare;

       private Mazzo mazzo;
       private Stack<Carta> carteScartate = new Stack<>();
       private List<Giocatore> listaGiocatoriPartita; // Lista dei nomi dei giocatori
       private int giocatoreCorrenteIndex = 0; // Indice del giocatore corrente nella lista dei giocatori
       private ImageView cartaIngrandita = null;
       private boolean haPescato = false; // Flag per indicare se il giocatore ha già pescato durante il suo turno

       private Map<Image, String> nomeCarte = new HashMap<>();
       private Map<ImageView, Boolean> cardStates = new HashMap<>();
       private Map<ImageView, Carta> carteAssociations = new HashMap<>();
       private Map<ImageView, Carta> carteGiocatoreCorrenteAssociations = new HashMap<>();
       private Map<ImageView, CartaInvisibile> carteAssociationsInv = new HashMap<>();

       @FXML private Label giocatore1;
       @FXML private Label giocatore2;
       @FXML private Label giocatore3;
   */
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
    public void giocaBot(ImageView pos1,ImageView pos2, ImageView pos3){

    }


}

/*
    public void giocare() {

    }

    
        public void ButtonScartare() {
            if (haPescato == true) {
                // Verifica se la carta ingrandita appartiene alla mano del giocatore corrente
                ImageView[] manoGiocatoreCorrente = getManoGiocatoreCorrente();
                if(Mazzo.mazzoRimescolato == true) {
                    carteScartate.clear();
                    Mazzo.mazzoRimescolato = false;
                    System.out.println("pila di carte scartate ripulita");
                }
                for (ImageView carta : manoGiocatoreCorrente) {
                    if (carta == cartaIngrandita) {
                        // Rimuovi l'immagine dalla carta selezionata solo se è nella mano del giocatore corrente e la aggiunge alla pila carteScartate
                        Carta cartaScartata = carteAssociations.get(carta);
                        carteScartate.push(cartaScartata);
                        mazzo.setCarteScartate(carteScartate);
                        cartaIngrandita.setImage(null);
                        cartaIngrandita = null;
                        break; // Esci dal ciclo una volta gestita la carta
                    }
                }
                // Passa al giocatore successivo
                passaAlProssimoGiocatore();
            }
        }


    private void passaAlProssimoGiocatore() {
        buttonPesca.setVisible(true);
        buttonGiocare.setVisible(false);
        buttonScartare.setVisible(false);
        // Incrementa l'indice del giocatore corrente e verifica se è necessario tornare al primo giocatore
        giocatoreCorrenteIndex = (giocatoreCorrenteIndex + 1) % 3;// listaGiocatoriPartita.size();

        haPescato = false; // Resetta il flag dopo che il giocatore ha giocato o scartato una carta
    }


        public void ButtonPesca() {
            ImageView[] manoGiocatoreCorrente = getManoGiocatoreCorrente();
            pescaCarta(manoGiocatoreCorrente[0], manoGiocatoreCorrente[1], manoGiocatoreCorrente[2]);
            haPescato = true; // Imposta il flag a true dopo che il giocatore ha pescato durante il suo turno
            buttonPesca.setVisible(false); // Nascondi il pulsante "Pesca"
            // Mostra i pulsanti "Scartare" e "Giocare"
            // Supponendo che i metodi per gestire questi pulsanti siano già implementati
            buttonScartare.setVisible(true);
            buttonGiocare.setVisible(true);

        }

    private void pescaCarta(ImageView pos1, ImageView pos2, ImageView pos3) {
        // Pesca una carta dal mazzo
        Carta cartaCasuale = mazzo.pesca();
        {
            // Assegna le immagini delle carte ai ImageView vuoti
            if (pos1.getImage() == null) {
                pos1.setImage(cartaCasuale.getImageView().getImage());
                carteAssociations.put(pos1, cartaCasuale); // Aggiungi l'associazione
            } else if (pos2.getImage() == null) {
                pos2.setImage(cartaCasuale.getImageView().getImage());
                carteAssociations.put(pos2, cartaCasuale); // Aggiungi l'associazione
            } else if (pos3.getImage() == null) {
                pos3.setImage(cartaCasuale.getImageView().getImage());
                carteAssociations.put(pos3, cartaCasuale); // Aggiungi l'associazione
            }
        } /*In questo modo, controllo se l'immagine associata a ciascuna ImageView è null,
     il che indica che la posizione è vuota e può essere usata per visualizzare la carta pescata.
     Se una delle ImageView è vuota, assegno l'immagine della carta pescata a quella posizione.
    Se tutte le posizioni sono occupate, la carta pescata non verrà visualizzata.*/


   // private ImageView[] getManoGiocatoreCorrente() {
     //   switch (giocatoreCorrenteIndex) {
         //   case 0:
       //         return new ImageView[]{g1_riga1_pos1, g1_riga1_pos2, g1_riga1_pos3};
          //  case 1:
            //    return new ImageView[]{g2_riga1_pos1, g2_riga1_pos2, g2_riga1_pos3};
          //  case 2:
            //    return new ImageView[]{g3_riga1_pos1, g3_riga1_pos2, g3_riga1_pos3};
          //  default:
            //    return new ImageView[]{};
        //}

   // }    }

