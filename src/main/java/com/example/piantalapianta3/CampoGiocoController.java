package com.example.piantalapianta3;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.scene.Node;

public class CampoGiocoController {

    public Button buttonPesca;
    @FXML
    private ImageView g1_riga1_pos1, g1_riga1_pos2, g1_riga1_pos3; // Esempio di ImageView per le carte del giocatore 1

    @FXML
    private ImageView g2_riga1_pos1, g2_riga1_pos2, g2_riga1_pos3; // Esempio di ImageView per le carte del giocatore 2

    @FXML
    private ImageView g3_riga1_pos1, g3_riga1_pos2, g3_riga1_pos3; // Esempio di ImageView per le carte del giocatore 3

    private Mazzo mazzo;

    public void handleiniziaPartita() {
        mazzo = new Mazzo(); // Inizializza il mazzo

        // Distribuisci 2 carte casuali ad ogni giocatore
        distribuisciCarte(g1_riga1_pos1, g1_riga1_pos2, g1_riga1_pos3);
        distribuisciCarte(g2_riga1_pos1, g2_riga1_pos2, g2_riga1_pos3);
        distribuisciCarte(g3_riga1_pos1, g3_riga1_pos2, g3_riga1_pos3);
        handleButtonInizia.setVisible(false);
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

    public void setListaGiocatori(List<String> listaGiocatoriPartita) {
    }

    public void handleScartare(ActionEvent actionEvent) {
    }

    public void handleButtonPesca(ActionEvent actionEvent) {
    }

    public void handleGiocare(ActionEvent actionEvent) {
    }


}