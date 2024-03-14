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
    @FXML
    private GridPane campoGiocoGridPane;

    @FXML
    private AnchorPane schermataScelta;

    @FXML
    private Button buttonGiocare;

    @FXML
    private Button buttonScartare;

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

    private Mazzo mazzo;

    private final double IMMAGINE_LARGHEZZA = 70;
    private final double IMMAGINE_ALTEZZA = 60;

    private ImageView cartaSelezionata;

    @FXML
    private GridPane gridPane;

    @FXML
    private void initialize() {
        mazzo = new Mazzo();
        tipoCartaToImageView = new HashMap<String, ImageView>();
        tipoCartaToImageView.put("ACQUA", acquaImageView);
        tipoCartaToImageView.put("LUCE", luceImageView);
        tipoCartaToImageView.put("CESOIE", cesoieImageView);
        tipoCartaToImageView.put("CASSA", cassaImageView);
        tipoCartaToImageView.put("FERTILIZZANTE", fertilizzanteImageView);
        tipoCartaToImageView.put("SEME", semeImageView);
        tipoCartaToImageView.put("PALA", palaImageView);
        rendiCarteInvisibili();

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
        schermataScelta.setVisible(false); // Nascondi la schermata di scelta all'inizio

        // Aggiungi il gestore dell'evento click per ogni carta
        for (ImageView imageView : tipoCartaToImageView.values()) {
            if (imageView != null) {
                imageView.setOnMouseClicked(event -> selezionaCarta(imageView));
                imageView.setOnMouseExited(event -> riduciCarta(imageView));
            }
        }
    }
    private void rendiCarteInvisibili() {
        for (Node nodo : gridPane.getChildren()) {
            if (nodo instanceof ImageView) {
                int riga = GridPane.getRowIndex(nodo);
                if (riga > 1) {
                    ImageView imageView = (ImageView) nodo;
                    imageView.setOpacity(0.1); // Imposta un'opacità per le carte dalla riga 2 in poi
                }
            }
        }
    }

    private void selezionaCarta(ImageView carta) {
        if (cartaSelezionata != null) {
            cartaSelezionata.setStyle(""); // Rimuovi lo stile dalla carta precedentemente selezionata
            riduciCarta(cartaSelezionata);
        }

        cartaSelezionata = carta;
        cartaSelezionata.setStyle("-fx-border-color: purple; -fx-border-width: 2px;"); // Applica lo stile alla carta selezionata
        ingrandisciCarta(carta);
    }

    private void ingrandisciCarta(ImageView carta) {
        carta.setFitWidth(IMMAGINE_LARGHEZZA * 1.2);
        carta.setFitHeight(IMMAGINE_ALTEZZA * 1.2);
    }

    private void riduciCarta(ImageView carta) {
        carta.setFitWidth(IMMAGINE_LARGHEZZA);
        carta.setFitHeight(IMMAGINE_ALTEZZA);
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

//private final double IMMAGINE_LARGHEZZA = 70;
 //   private final double IMMAGINE_ALTEZZA = 60;

    public ImageView aggiungiCartaAlleMani(String coordinate, Carta carta) {
        HBox manoGiocatore = coordinateToHBox.get(coordinate);
        if (manoGiocatore != null) {
            ImageView imageView = new ImageView();
            imageView.setFitWidth(IMMAGINE_LARGHEZZA);
            imageView.setFitHeight(IMMAGINE_ALTEZZA);
/*            Image image = new Image(imageView.getImage());
            imageView.setImage(image);*/

            // Aggiungi un evento di click per selezionare la carta
            imageView.setOnMouseClicked(event -> {
                if (cartaSelezionata == null) {
                    cartaSelezionata = imageView;
                    imageView.setStyle("-fx-border-color: blue; -fx-border-width: 2px;");
                } else {
                    cartaSelezionata.setStyle("");
                    cartaSelezionata = imageView;
                    cartaSelezionata.setStyle("-fx-border-color: blue; -fx-border-width: 2px;");
                }
            });

            // Aggiungi eventi onMouseEntered e onMouseExited per ingrandire le carte (rimangono inalterate)
            imageView.setOnMouseEntered(event -> {
                imageView.setFitWidth(IMMAGINE_LARGHEZZA * 1.2);
                imageView.setFitHeight(IMMAGINE_ALTEZZA * 1.2);
            });
            imageView.setOnMouseExited(event -> {
                imageView.setFitWidth(IMMAGINE_LARGHEZZA);
                imageView.setFitHeight(IMMAGINE_ALTEZZA);
            });

            manoGiocatore.getChildren().add(imageView);
            return imageView;
        }
        return null;
    }




    private int turnoGiocatore = 1; // Inizia con il primo giocatore

    private void passaAlProssimoTurno() {
        // Incrementa il turno al prossimo giocatore
        turnoGiocatore++;
        if (turnoGiocatore > 3) { // Se abbiamo 3 giocatori, torna al primo dopo il terzo
            turnoGiocatore= 1;
        }
    }



    @FXML
    public void handleButtonPesca(ActionEvent event) {

        if (turnoGiocatore == 1) {
            Carta cartaPescata = mazzo.pesca();
            aggiungiCartaAlleMani("1,6", cartaPescata);
            turnoGiocatore = 2; // Passiamo al giocatore 2
        } else if (turnoGiocatore == 2) {
            Carta cartaPescata = mazzo.pesca();
            aggiungiCartaAlleMani("2,6", cartaPescata);
            turnoGiocatore = 3; // Passiamo al giocatore 3
        } else if (turnoGiocatore == 3) {
            Carta cartaPescata = mazzo.pesca();
            aggiungiCartaAlleMani("3,6", cartaPescata);
            turnoGiocatore = 1; // Ritorniamo al giocatore 1
        }
        schermataScelta.setVisible(true);
    }

        private boolean èTurnoGiocatoreCorrente() {
            // Verifica se è il turno del giocatore corrente
            return turnoGiocatore == 1; // Modifica per ogni giocatore se necessario
        }

        private String getCoordinateGiocatore(int numeroGiocatore) {
            // Ritorna le coordinate corrispondenti all'HBox del giocatore
            switch (numeroGiocatore) {
                case 1:
                    return "1,6";
                case 2:
                    return "2,6";
                case 3:
                    return "3,6";
                default:
                    return "1,6"; // Ritorna al primo giocatore se non è valido
            }
        }


    public void handleGiocare(ActionEvent event) {
        // Logica quando il giocatore sceglie di "Giocare"
        System.out.println("Giocatore ha scelto di Giocare.");
        // Esegui le azioni relative al "Giocare"
        // Nascondi la schermata di scelta
        schermataScelta.setVisible(false);
    }

    public void handleScartare(ActionEvent event) {
        // Logica quando il giocatore sceglie di "Scartare"
        System.out.println("Giocatore ha scelto di Scartare.");
        // Esegui le azioni relative allo "Scartare"
        // Nascondi la schermata di scelta
        schermataScelta.setVisible(false);
    }

    public void setListaGiocatori(List<String> listaGiocatoriPartita) {
    }
}

