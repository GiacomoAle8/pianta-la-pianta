package com.example.piantalapianta3;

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

        // Aggiungi le carte alle mani dei giocatori
        aggiungiCarteAlleMani(manoGiocatore1HBox, manoGiocatore2HBox, manoGiocatore3HBox);
    }




















}