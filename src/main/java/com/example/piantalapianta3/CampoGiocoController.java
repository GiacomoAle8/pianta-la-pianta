package com.example.piantalapianta3;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

import java.lang.reflect.Field;

public class CampoGiocoController {
    @FXML
    private GridPane campoGiocoGridPane;

    @FXML
    private HBox manoGiocatore1HBox;

    @FXML
    private HBox manoGiocatore2HBox;

    @FXML
    private HBox manoGiocatore3HBox;
    @FXML
    private ImageView acquaImageView;

    @FXML
    private ImageView luceImageView;

    @FXML
    private ImageView cesoieImageView;

    @FXML
    private ImageView cassaImageView;

    @FXML
    private ImageView fertilizzanteImageView;

    @FXML
    private ImageView semeImageView;

    @FXML
    private ImageView palaImageView;


    @FXML
    private void initialize() {
        associaImageViewAlleCarte();
    }

    private void associaImageViewAlleCarte() {
        Field[] fields = this.getClass().getDeclaredFields();
        for (Field field : fields) {
            if (field.getType().equals(ImageView.class)) {
                String nomeCampo = field.getName();
                String tipoCarta = nomeCampo.substring(0, nomeCampo.indexOf("ImageView"));
                TipoCarta carta = TipoCarta.valueOf(tipoCarta.toUpperCase());

                try {
                    field.setAccessible(true);
                    ImageView imageView = (ImageView) field.get(this);
                    String imagePath = carta.getImagePath();
                    Image image = new Image(imagePath);
                    imageView.setImage(image);
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @FXML
    private void iniziaPartita(ActionEvent event) {
        // Distribuisci le carte ai giocatori
        distribuisciCarteAiGiocatori();

    }
    private void distribuisciCarteAiGiocatori() {
        // Assumi che il mazzo sia già stato mescolato
        // Distribuisci le carte ai giocatori secondo la logica LIFO
        Mazzo mazzo = new Mazzo();
        for (int i = 0; i < 2; i++) {
            Carta cartaPescataGiocatore1 = mazzo.pesca();
            Carta cartaPescataGiocatore2 = mazzo.pesca();
            Carta cartaPescataGiocatore3 = mazzo.pesca();

            // Aggiungi le carte pescate alle mani dei giocatori
            aggiungiCartaAlleMani(manoGiocatore1HBox, cartaPescataGiocatore1);
            aggiungiCartaAlleMani(manoGiocatore2HBox, cartaPescataGiocatore2);
            aggiungiCartaAlleMani(manoGiocatore3HBox, cartaPescataGiocatore3);
        }
    }

    public ImageView aggiungiCartaAlleMani(HBox manoGiocatore, Carta carta) {
        ImageView imageView = new ImageView(new Image(carta.getUrlImmagine()));
        manoGiocatore.getChildren().add(imageView);
        return imageView;
    }


    public void handleButtonPesca(ActionEvent event) {
    }
}