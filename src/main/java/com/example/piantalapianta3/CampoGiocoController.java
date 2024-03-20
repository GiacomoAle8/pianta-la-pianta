package com.example.piantalapianta3;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.scene.Node;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;


public class CampoGiocoController implements Initializable {



    @FXML
    private ImageView g1_riga1_pos1, g1_riga1_pos2, g1_riga1_pos3; // Esempio di ImageView per le carte del giocatore 1

    @FXML
    private ImageView g2_riga1_pos1, g2_riga1_pos2, g2_riga1_pos3; // Esempio di ImageView per le carte del giocatore 2

    @FXML
    private ImageView g3_riga1_pos1, g3_riga1_pos2, g3_riga1_pos3; // Esempio di ImageView per le carte del giocatore 3

    private Mazzo mazzo;

    public Button handleButtonInizia;

    public Button buttonPesca;
    private List<String> listaGiocatoriPartita; // Lista dei nomi dei giocatori
    private int giocatoreCorrenteIndex = 0; // Indice del giocatore corrente nella lista dei giocatori
    private Map<ImageView, Boolean> cardStates = new HashMap<>();
    private ImageView cartaIngrandita = null;

    public void handleiniziaPartita() {
        mazzo = new Mazzo(); // Inizializza il mazzo

        // Distribuisci 2 carte casuali ad ogni giocatore
        distribuisciCarte(g1_riga1_pos1, g1_riga1_pos2, g1_riga1_pos3);
        distribuisciCarte(g2_riga1_pos1, g2_riga1_pos2, g2_riga1_pos3);
        distribuisciCarte(g3_riga1_pos1, g3_riga1_pos2, g3_riga1_pos3);
        handleButtonInizia.setVisible(false);
        // Imposta il primo giocatore come giocatore corrente
        giocatoreCorrenteIndex = 0;
    }

    private void distribuisciCarte(ImageView carta1, ImageView carta2, ImageView carta3) {
        // Pesca due carte dal mazzo
        Carta cartaCasuale1 = mazzo.pesca();
        Carta cartaCasuale2 = mazzo.pesca();

        // Assegna le immagini delle carte ai ImageView
        if (cartaCasuale1 != null) {
            carta1.setImage(cartaCasuale1.getImageView().getImage());
        }
        if (cartaCasuale2 != null) {
            carta2.setImage(cartaCasuale2.getImageView().getImage());
        }
    }


    public void handleButtonPesca() {
        ImageView[] manoGiocatoreCorrente = getManoGiocatoreCorrente();
        pescaCarta(manoGiocatoreCorrente[0], manoGiocatoreCorrente[1], manoGiocatoreCorrente[2]);
       /* if(giocatoreCorrenteIndex==0)
            pescaCarta(g1_riga1_pos1, g1_riga1_pos2, g1_riga1_pos3);
        else if(giocatoreCorrenteIndex==1)
            pescaCarta(g2_riga1_pos1, g2_riga1_pos2, g2_riga1_pos3);
        else if(giocatoreCorrenteIndex==2)
            pescaCarta(g3_riga1_pos1, g3_riga1_pos2, g3_riga1_pos3);*/
        //in base al turno in cui siamo passo al metodo le coordinate
        // della mano del giocatore interessato
    }
    private void pescaCarta(ImageView pos1, ImageView pos2, ImageView pos3) {
        // Pesca una carta dal mazzo
        Carta cartaCasuale = mazzo.pesca();

        // Assegna le immagini delle carte ai ImageView vuoti
        if (pos1.getImage() == null) {
            pos1.setImage(cartaCasuale.getImageView().getImage());
        } else if (pos2.getImage() == null) {
            pos2.setImage(cartaCasuale.getImageView().getImage());
        } else if (pos3.getImage() == null) {
            pos3.setImage(cartaCasuale.getImageView().getImage());
        }
    } /*In questo modo, controllo se l'immagine associata a ciascuna ImageView è null,
     il che indica che la posizione è vuota e può essere usata per visualizzare la carta pescata.
     Se una delle ImageView è vuota, assegno l'immagine della carta pescata a quella posizione.
    Se tutte le posizioni sono occupate, la carta pescata non verrà visualizzata.*/

    public void handleGiocare() {
        // Implementa la logica per permettere al giocatore corrente di giocare una carta

        // Passa al giocatore successivo
        passaAlProssimoGiocatore();
    }

    public void handleScartare(ActionEvent actionEvent) {
        if (cartaIngrandita != null) {
            // Rimuovi l'immagine dalla carta selezionata
            cartaIngrandita.setImage(null);
            cartaIngrandita = null;
        }
        // Passa al giocatore successivo
        passaAlProssimoGiocatore();
    }

    @FXML
    private void handleCardClicked(MouseEvent event) {
        ImageView card = (ImageView) event.getSource();
        Boolean isEnlarged = cardStates.getOrDefault(card, false);

        if (!isEnlarged) {
            card.setFitWidth(card.getFitWidth() * 1.2);
            card.setFitHeight(card.getFitHeight() * 1.2);
            cardStates.put(card, true);
            resetOtherCards(card);
            cartaIngrandita = card; // Memorizza la carta attualmente ingrandita
        }
    }
    /*In questo modo, quando una carta viene ingrandita, memorizziamo il riferimento
     a quella carta nella variabile cartaIngrandita. Quando si clicca su "Scartare",
     controlliamo se questa variabile non è nulla, il che significa che una carta
     è stata ingrandita. Se è così, rimuoviamo l'immagine dalla carta selezionata
     e impostiamo cartaIngrandita su null. Questo assicura che solo la carta attualmente
      ingrandita venga rimossa quando si clicca su "Scartare". */


    private void passaAlProssimoGiocatore() {
        // Incrementa l'indice del giocatore corrente e verifica se è necessario tornare al primo giocatore
        giocatoreCorrenteIndex = (giocatoreCorrenteIndex + 1) % listaGiocatoriPartita.size();
    }

    public void setListaGiocatori(List<String> listaGiocatoriPartita) {
        this.listaGiocatoriPartita = listaGiocatoriPartita;
    }
    private ImageView[] getManoGiocatoreCorrente() {
        switch (giocatoreCorrenteIndex) {
            case 0:
                return new ImageView[]{g1_riga1_pos1, g1_riga1_pos2, g1_riga1_pos3};
            case 1:
                return new ImageView[]{g2_riga1_pos1, g2_riga1_pos2, g2_riga1_pos3};
            case 2:
                return new ImageView[]{g3_riga1_pos1, g3_riga1_pos2, g3_riga1_pos3};
            default:
                return new ImageView[]{};
        }
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // Inizializza lo stato delle carte
        initializeCardStates();
    }

    private void initializeCardStates() {
        // Inizializza lo stato di tutte le carte come non ingrandite
        cardStates.put(g1_riga1_pos1, false);
        cardStates.put(g1_riga1_pos2, false);
        cardStates.put(g1_riga1_pos3, false);
        cardStates.put(g2_riga1_pos1, false);
        cardStates.put(g2_riga1_pos2, false);
        cardStates.put(g2_riga1_pos3, false);
        cardStates.put(g3_riga1_pos1, false);
        cardStates.put(g3_riga1_pos2, false);
        cardStates.put(g3_riga1_pos3, false);
    }

    //metodo per rimettere la carta selezionata precedentemente a grandezza naturale
    private void resetOtherCards(ImageView currentCard) {
        for (ImageView card : cardStates.keySet()) {
            if (card != currentCard && cardStates.get(card)) {
                card.setFitWidth(card.getFitWidth() / 1.2);
                card.setFitHeight(card.getFitHeight() / 1.2);
                cardStates.put(card, false);
            }
        }
    }


}