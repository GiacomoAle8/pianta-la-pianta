package com.example.piantalapianta3;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

import java.util.HashMap;
import java.util.Map;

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

    private Map<String, ImageView> tipoCartaToImageView;
    private Map<String, HBox> coordinateToHBox;

    @FXML
    private void initialize() {
        tipoCartaToImageView = new HashMap<String, ImageView>();
        tipoCartaToImageView.put("ACQUA", acquaImageView);
        tipoCartaToImageView.put("LUCE", luceImageView);
        tipoCartaToImageView.put("CESOIE", cesoieImageView);
        tipoCartaToImageView.put("CASSA", cassaImageView);
        tipoCartaToImageView.put("FERTILIZZANTE", fertilizzanteImageView);
        tipoCartaToImageView.put("SEME", semeImageView);
        tipoCartaToImageView.put("PALA", palaImageView);

        // Assicurati che i percorsi delle immagini siano corretti
        associaImageViewAlleCarte(TipoCarta.ACQUA, "acqua_carta_finita.png");
        associaImageViewAlleCarte(TipoCarta.LUCE, "luce_carta_finita.png");
        associaImageViewAlleCarte(TipoCarta.CESOIE, "cesoie_carta_finita.png");
        associaImageViewAlleCarte(TipoCarta.CASSA, "cassa_carta_finita.png");
        associaImageViewAlleCarte(TipoCarta.FERTILIZZANTE, "fertilizzante_carta_finita.png");
        associaImageViewAlleCarte(TipoCarta.SEME, "seme_carta_finita.png");
        associaImageViewAlleCarte(TipoCarta.PALA, "pala_carta_finita.png");

        coordinateToHBox = new HashMap<>();
        coordinateToHBox.put("1,6", manoGiocatore1HBox);
        coordinateToHBox.put("2,6", manoGiocatore2HBox);
        coordinateToHBox.put("3,6", manoGiocatore3HBox);
    }

    private void associaImageViewAlleCarte(TipoCarta tipoCarta, String imagePath) {
        ImageView imageView = tipoCartaToImageView.get(tipoCarta.toString());
        if (imageView != null) {
            Image image = new Image(imagePath);
            imageView.setImage(image);
        } else {
            System.out.println("ImageView non trovata per la carta: " + tipoCarta.toString());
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
            aggiungiCartaAlleMani("1,6", cartaPescataGiocatore1);
            aggiungiCartaAlleMani("2,6", cartaPescataGiocatore2);
            aggiungiCartaAlleMani("3,6", cartaPescataGiocatore3);
        }
    }

    private final double IMMAGINE_LARGHEZZA = 50;
    private final double IMMAGINE_ALTEZZA = 50;

    public ImageView aggiungiCartaAlleMani(String coordinate, Carta carta) {
        HBox manoGiocatore = coordinateToHBox.get(coordinate);
        if (manoGiocatore != null) {
            ImageView imageView = new ImageView();
            imageView.setFitWidth(IMMAGINE_LARGHEZZA);
            imageView.setFitHeight(IMMAGINE_ALTEZZA);
            Image image = new Image(carta.getUrlImmagine());
            imageView.setImage(image);
            manoGiocatore.getChildren().add(imageView);
            return imageView;
        }
        return null;
    }

    @FXML
    public void handleButtonPesca(ActionEvent event) {
        // TODO: Implementazione del gestore per il pulsante di Pesca
    }
}
