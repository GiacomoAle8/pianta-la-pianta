//package com.example.piantalapianta3;
//import javafx.event.ActionEvent;
//import javafx.fxml.FXML;
//import javafx.scene.control.Button;
//import javafx.scene.control.Label;
//import javafx.scene.image.Image;
//import java.util.Stack;
//import javafx.scene.image.ImageView;
//import javafx.scene.input.MouseEvent;
//import javafx.scene.layout.GridPane;
//import javafx.scene.layout.HBox;
//import javafx.scene.layout.AnchorPane;
//import javafx.scene.layout.VBox;
//import java.nio.file.Paths;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import javafx.scene.Node;
//import java.net.URL;
//import java.util.ResourceBundle;
//import javafx.fxml.Initializable;
//import java.util.Arrays;
//import java.nio.file.FileSystems;
//import java.nio.file.Path;
//public class CampoGiocoController implements Initializable {
//
//    @FXML
//    private ImageView g1_riga1_pos1, g1_riga1_pos2, g1_riga1_pos3, g1_riga2_pos1, g1_riga2_pos2, g1_riga2_pos3,
//        g1_riga3_pos1, g1_riga3_pos2, g1_riga4_pos1, g1_riga4_pos2, g1_riga4_pos3, g1_riga5_pos1, g1_riga5_pos2,
//        g2_riga1_pos1, g2_riga1_pos2, g2_riga1_pos3,
//        g2_riga2_pos1, g2_riga2_pos2, g2_riga2_pos3,
//        g2_riga3_pos1, g2_riga3_pos2,
//        g2_riga4_pos1, g2_riga4_pos2, g2_riga4_pos3,
//        g2_riga5_pos1, g2_riga5_pos2,
//        g3_riga1_pos1, g3_riga1_pos2, g3_riga1_pos3,
//        g3_riga2_pos1, g3_riga2_pos2, g3_riga2_pos3,
//        g3_riga3_pos1, g3_riga3_pos2,
//        g3_riga4_pos1, g3_riga4_pos2, g3_riga4_pos3,
//        g3_riga5_pos1, g3_riga5_pos2;
//
//    public Button handleButtonInizia;
//    public Button buttonPesca;
//    public Button buttonScartare;
//    public Button buttonGiocare;
//
//    private Mazzo mazzo;
//    private Stack<Carta>carteScartate = new Stack<>();
//    private List<Giocatore> listaGiocatoriPartita; // Lista dei nomi dei giocatori
//    private int giocatoreCorrenteIndex = 0; // Indice del giocatore corrente nella lista dei giocatori
//    private ImageView cartaIngrandita = null;
//    private boolean haPescato = false; // Flag per indicare se il giocatore ha già pescato durante il suo turno
//
//    private Map<Image, String> nomeCarte = new HashMap<>();
//    private Map<ImageView, Boolean> cardStates = new HashMap<>();
//    private Map<ImageView, Carta> carteAssociations = new HashMap<>();
//    private Map<ImageView, Carta> carteGiocatoreCorrenteAssociations = new HashMap<>();
//    private Map<ImageView, CartaInvisibile> carteAssociationsInv = new HashMap<>();
//
//  @FXML private Label giocatore1;
//    @FXML private Label giocatore2;
//    @FXML private Label giocatore3;
//    @Override
//    public void initialize(URL url, ResourceBundle resourceBundle) {
//        // Inizializza lo stato dei bottoni
//        buttonPesca.setVisible(false); // Nascondi il pulsante "Pesca"
//        buttonScartare.setVisible(false); // Nascondi il pulsante "Scartare"
//        buttonGiocare.setVisible(false); // Nascondi il pulsante "Giocare"
//        // Inizializza lo stato delle carte
//        initializeCardStates();
//        // Inizializza le carte invisibili
//        initializeCarteInvisibili();
//        giocatore1.setText("Thomas");
//        giocatore2.setText("Giacomo");
//        giocatore3.setText("Lorenzo");
//    }
//
//    private void initializeCardStates() {
//        // Inizializza lo stato di tutte le carte come non ingrandite
//        cardStates.put(g1_riga1_pos1, false);
//        cardStates.put(g1_riga1_pos2, false);
//        cardStates.put(g1_riga1_pos3, false);
//        cardStates.put(g2_riga1_pos1, false);
//        cardStates.put(g2_riga1_pos2, false);
//        cardStates.put(g2_riga1_pos3, false);
//        cardStates.put(g3_riga1_pos1, false);
//        cardStates.put(g3_riga1_pos2, false);
//        cardStates.put(g3_riga1_pos3, false);
//    }
//
//    public void handleiniziaPartita() {
//        mazzo = new Mazzo(); // Inizializza il mazzo
//
//        // Distribuisci 2 carte casuali ad ogni giocatore
//        distribuisciCarte(g1_riga1_pos1, g1_riga1_pos2, g1_riga1_pos3);
//        distribuisciCarte(g2_riga1_pos1, g2_riga1_pos2, g2_riga1_pos3);
//        distribuisciCarte(g3_riga1_pos1, g3_riga1_pos2, g3_riga1_pos3);
//        handleButtonInizia.setVisible(false);
//        buttonPesca.setVisible(true); // Mostra il pulsante "Pesca"
//        // Imposta il primo giocatore come giocatore corrente
//        giocatoreCorrenteIndex = 0;
//    }
//
//    private void distribuisciCarte(ImageView carta1, ImageView carta2, ImageView carta3) {
//        // Pesca due carte dal mazzo
//        Carta cartaCasuale1 = mazzo.pesca();
//        Carta cartaCasuale2 = mazzo.pesca();
//
//        // Assegna le immagini delle carte ai ImageView
//        if (cartaCasuale1 != null) {
//            carta1.setImage(cartaCasuale1.getImageView().getImage());
//            carteAssociations.put(carta1, cartaCasuale1); // Aggiungi l'associazione
//        }
//        if (cartaCasuale2 != null) {
//            carta2.setImage(cartaCasuale2.getImageView().getImage());
//            carteAssociations.put(carta2, cartaCasuale2); // Aggiungi l'associazione
//        }
//    }
//
//
//    public void handleButtonPesca() {
//        ImageView[] manoGiocatoreCorrente = getManoGiocatoreCorrente();
//        pescaCarta(manoGiocatoreCorrente[0], manoGiocatoreCorrente[1], manoGiocatoreCorrente[2]);
//        haPescato = true; // Imposta il flag a true dopo che il giocatore ha pescato durante il suo turno
//        buttonPesca.setVisible(false); // Nascondi il pulsante "Pesca"
//        // Mostra i pulsanti "Scartare" e "Giocare"
//        // Supponendo che i metodi per gestire questi pulsanti siano già implementati
//        buttonScartare.setVisible(true);
//        buttonGiocare.setVisible(true);
//
//    }
//    private void pescaCarta(ImageView pos1, ImageView pos2, ImageView pos3) {
//        // Pesca una carta dal mazzo
//        Carta cartaCasuale = mazzo.pesca();
//         {
//            // Assegna le immagini delle carte ai ImageView vuoti
//            if (pos1.getImage() == null) {
//                pos1.setImage(cartaCasuale.getImageView().getImage());
//                carteAssociations.put(pos1, cartaCasuale); // Aggiungi l'associazione
//            } else if (pos2.getImage() == null) {
//                pos2.setImage(cartaCasuale.getImageView().getImage());
//                carteAssociations.put(pos2, cartaCasuale); // Aggiungi l'associazione
//            } else if (pos3.getImage() == null) {
//                pos3.setImage(cartaCasuale.getImageView().getImage());
//                carteAssociations.put(pos3, cartaCasuale); // Aggiungi l'associazione
//            }
//        } /*In questo modo, controllo se l'immagine associata a ciascuna ImageView è null,
//     il che indica che la posizione è vuota e può essere usata per visualizzare la carta pescata.
//     Se una delle ImageView è vuota, assegno l'immagine della carta pescata a quella posizione.
//    Se tutte le posizioni sono occupate, la carta pescata non verrà visualizzata.*/
//    }
//
//    @FXML
//    private void handleCardClicked(MouseEvent event) {
//        ImageView card = (ImageView) event.getSource();
//        // Ottieni la mano del giocatore corrente utilizzando l'indice
//        ImageView[] manoGiocatoreCorrente = getManoGiocatoreCorrente();
//        // Controlla se la carta cliccata è nella mano del giocatore corrente
//        for (ImageView carta : manoGiocatoreCorrente) {
//            if (carta == card) {
//                Boolean isEnlarged = cardStates.getOrDefault(card, false);
//                if (!isEnlarged) {
//                    card.setFitWidth(card.getFitWidth() * 1.2);
//                    card.setFitHeight(card.getFitHeight() * 1.2);
//                    cardStates.put(card, true);
//                    resetOtherCards(card);
//                    cartaIngrandita = card; // Memorizza la carta attualmente ingrandita
//
//                    System.out.println("Nome della carta selezionata: " + determinaNomeCarta(cartaIngrandita));
//                }
//                break;
//            }
//        }
//    }
//    /*In questo modo, quando una carta viene ingrandita, memorizziamo il riferimento
//     a quella carta nella variabile cartaIngrandita. Quando si clicca su "Scartare",
//     controlliamo se questa variabile non è nulla, il che significa che una carta
//     è stata ingrandita. Se è così, rimuoviamo l'immagine dalla carta selezionata
//     e impostiamo cartaIngrandita su null. Questo assicura che solo la carta attualmente
//      ingrandita venga rimossa quando si clicca su "Scartare". */
//
//    private void initializeCarteInvisibili() {
//        CartaInvisibile[][] carteInvisibili = new CartaInvisibile[][]{
//                {new CartaInvisibile("SEME"), new CartaInvisibile("PALA"), new CartaInvisibile("ACQUA")},
//                {new CartaInvisibile("LUCE"), new CartaInvisibile("ACQUA")},
//                {new CartaInvisibile("LUCE"), new CartaInvisibile("FERTILIZZANTE"), new CartaInvisibile("ACQUA")},
//                {new CartaInvisibile("CESOIE"), new CartaInvisibile("CASSA")},
//                {new CartaInvisibile("SEME"), new CartaInvisibile("PALA"), new CartaInvisibile("ACQUA")},
//                {new CartaInvisibile("LUCE"), new CartaInvisibile("ACQUA")},
//                {new CartaInvisibile("LUCE"), new CartaInvisibile("FERTILIZZANTE"), new CartaInvisibile("ACQUA")},
//                {new CartaInvisibile("CESOIE"), new CartaInvisibile("CASSA")},
//                {new CartaInvisibile("SEME"), new CartaInvisibile("PALA"), new CartaInvisibile("ACQUA")},
//                {new CartaInvisibile("LUCE"), new CartaInvisibile("ACQUA")},
//                {new CartaInvisibile("LUCE"), new CartaInvisibile("FERTILIZZANTE"), new CartaInvisibile("ACQUA")},
//                {new CartaInvisibile("CESOIE"), new CartaInvisibile("CASSA")}
//        };
//
//        for (int i = 0; i < carteInvisibili.length; i++) {
//            for (int j = 0; j < carteInvisibili[i].length; j++) {
//                CartaInvisibile cartaInvisibile = carteInvisibili[i][j];
//                String nomeCartaInvisibile = cartaInvisibile.getId();
//                // Aggiungi l'associazione solo se il nome della carta non è vuoto
//                if (!nomeCartaInvisibile.isEmpty()) {
//                    // Trova l'ImageView corrispondente alla carta invisibile
//                    ImageView cartaView = getPosizioneCarta(i, j);
//                    System.out.println(nomeCartaInvisibile);
//                    System.out.println(i+ " " +j);
//                    // Aggiungi l'associazione nella HashMap
//                    carteAssociationsInv.put(cartaView, cartaInvisibile);
//                }
//            }
//        }
//    }
//
//    // Metodo per gestire il gioco di una carta
//    public void handleGiocare() {
//        if (haPescato && cartaIngrandita != null) {
//            ImageView cartaDaGiocare = null;
//            for (ImageView carta : getManoGiocatoreCorrente()) {
//                if (carta == cartaIngrandita) {
//                    cartaDaGiocare = carta;
//                    break;
//                }
//            }
//            if (cartaDaGiocare != null) {
//                String nomeCartaDaGiocare = determinaNomeCarta(cartaDaGiocare);
//                if (nomeCartaDaGiocare != null) {
//                    // Trova la posizione libera nel campo del giocatore corrente
//                    ImageView posizioneLibera = trovaPosizioneLibera(nomeCartaDaGiocare, giocatoreCorrenteIndex);
//                    if (posizioneLibera != null) {
//                        // Imposta l'immagine della carta da giocare nella posizione libera
//                        posizioneLibera.setImage(cartaDaGiocare.getImage());
//                        // Rimuovi l'associazione della carta dalla mano del giocatore corrente
//                        carteAssociations.remove(cartaDaGiocare);
//                        // Rimuovi l'associazione della carta invisibile sostituita dalla mappa
//                        carteAssociationsInv.remove(posizioneLibera);// Memorizza l'associazione della carta giocata nel campo del giocatore corrente
//                      //  carteGiocatoreCorrenteAssociations.put(cartaPosizioneLibera, carteAssociations.get(cartaDaGiocare));
//   //IMPORTANTE SE SERVE RIMETTI                   //  carteGiocatoreCorrenteAssociations.put(posizioneLibera, carteAssociations.get(cartaDaGiocare));
//                        // Rimuovi l'immagine della carta giocata dalla mano del giocatore corrente
//                        cartaDaGiocare.setImage(null);
//                        // Passa al prossimo giocatore
//                        passaAlProssimoGiocatore();
//                    } else {
//                        System.err.println("Nessuna posizione libera trovata per la carta " + nomeCartaDaGiocare);
//                    }
//                } else {
//                    System.err.println("Il nome della carta è null. Assicurati che determinaNomeCarta() restituisca un valore non null.");
//                }
//            }
//        } else {
//            System.err.println("Il giocatore non ha pescato una carta o non è stata selezionata alcuna carta.");
//        }
//    }
//
//    // Metodo per determinare il nome della carta basandosi sull'immagine della carta
//    private String determinaNomeCarta(ImageView cartaImageView) {
//        // Ottieni l'istanza di Carta associata all'ImageView
//        Carta carta = carteAssociations.get(cartaImageView);
//        if (carta != null) {
//            // Se l'istanza di Carta è presente, ottieni il nome della carta
//            return carta.getId();
//        } else {
//            // Gestisci il caso in cui non ci sia nessuna istanza di Carta associata
//            return "Nome non disponibile";
//        }
//    }
//    private String determinaNomeCartaINVISIBILI(ImageView cartaImageView) {
//        // Ottieni l'istanza di Carta associata all'ImageView
//        CartaInvisibile carta = carteAssociationsInv.get(cartaImageView);
//        if (carta != null) {
//            // Se l'istanza di Carta è presente, ottieni il nome della carta
//            System.out.println(carta.getId());
//            return carta.getId();
//        } else {
//            // Gestisci il caso in cui non ci sia nessuna istanza di Carta associata
//            System.out.println("posizione già occupata");
//            return "Nome non disponibile";
//        }
//    }
//    public ImageView trovaPosizioneLibera(String nomeCarta, int giocatoreCorrenteIndex) {
//        ImageView[][] campoGiocoGiocatoreCorrente = null;
//        switch (giocatoreCorrenteIndex) {
//            case 0:
//                campoGiocoGiocatoreCorrente = new ImageView[][] {
//                        {g1_riga2_pos1, g1_riga2_pos2, g1_riga2_pos3},
//                        {g1_riga3_pos1, g1_riga3_pos2},
//                        {g1_riga4_pos1, g1_riga4_pos2, g1_riga4_pos3},
//                        {g1_riga5_pos1, g1_riga5_pos2}
//                };
//                break;
//            case 1:
//                campoGiocoGiocatoreCorrente = new ImageView[][] {
//                        {g2_riga2_pos1, g2_riga2_pos2, g2_riga2_pos3},
//                        {g2_riga3_pos1, g2_riga3_pos2},
//                        {g2_riga4_pos1, g2_riga4_pos2, g2_riga4_pos3},
//                        {g2_riga5_pos1, g2_riga5_pos2}
//                };
//                break;
//            case 2:
//                campoGiocoGiocatoreCorrente = new ImageView[][] {
//                        {g3_riga2_pos1, g3_riga2_pos2, g3_riga2_pos3},
//                        {g3_riga3_pos1, g3_riga3_pos2},
//                        {g3_riga4_pos1, g3_riga4_pos2, g3_riga4_pos3},
//                        {g3_riga5_pos1, g3_riga5_pos2}
//                };
//                break;
//            default:
//                System.err.println("Turno non valido.");
//                return null;
//        }
//        int livelloCorrente=0;
//
//        while (livelloCorrente < campoGiocoGiocatoreCorrente.length) {
//            boolean rigaCompleta = isRigaCompleta(giocatoreCorrenteIndex, livelloCorrente);
//            System.out.println(rigaCompleta);
//            if (!rigaCompleta) {
//                // Se la riga del livello corrente non è completa, cerca la posizione libera in questo livello
//                for (int j = 0; j < campoGiocoGiocatoreCorrente[livelloCorrente].length; j++) {
//                    ImageView carta = campoGiocoGiocatoreCorrente[livelloCorrente][j];
//                    String nomeCartaInvisibile = determinaNomeCartaINVISIBILI(carta);
//                    if (nomeCarta.equals(nomeCartaInvisibile)) {
//                        return carta; // Restituisce l'ImageView della carta trovata
//                    }
//                }
//                // Se non trova una posizione libera nel livello corrente, esci dal ciclo
//                break;
//
//            }
//            else {
//                // Se la riga del livello corrente è completa, passa al livello successivo
//                livelloCorrente++;
//                System.out.println("sei a livello: "+livelloCorrente);
//            }
//        }
//        return null; // Nessuna posizione libera trovata o nomeCarta è null
//    }
//      /*  if (nomeCarta != null) {
//            for (int i = 0; i < campoGiocoGiocatoreCorrente.length; i++) {
//                boolean rigaCompleta = isRigaCompleta(giocatoreCorrenteIndex, i);
//                while(rigaCompleta)
//                    i++;
//                    for (int j = 0; j < campoGiocoGiocatoreCorrente[i].length; j++) {
//                        ImageView carta = campoGiocoGiocatoreCorrente[i][j];
//                        System.out.println(carta);
//                        String nomeCartaInvisibile = determinaNomeCartaINVISIBILI(carta);
//                        System.out.println(nomeCartaInvisibile);
//                        System.out.println(i + " " + j);
//                        if (nomeCarta.equals(nomeCartaInvisibile)) {
//                            return carta; // Restituisce l'ImageView della carta trovata
//                        }
//                    }
//                }
//            }
//        return null; // Nessuna posizione libera trovata o nomeCarta è null
//    }*/
//
//    private ImageView getPosizioneCarta( int i, int j) {
//        // Restituisce l'ImageView corrispondente alla posizione specificata del giocatore specificato
//        // Questa implementazione dipenderà dalla tua struttura di dati e dalla rappresentazione delle carte nel campo di gioco
//        ImageView[][] campoGioco = null;
//        //   switch (giocatoreIndex) {
//        //     case 0:
//        campoGioco= new ImageView[][]{
//                {g1_riga2_pos1, g1_riga2_pos2, g1_riga2_pos3},
//                {g1_riga3_pos1, g1_riga3_pos2},
//                {g1_riga4_pos1, g1_riga4_pos2, g1_riga4_pos3},
//                {g1_riga5_pos1, g1_riga5_pos2},
//                {g2_riga2_pos1, g2_riga2_pos2, g2_riga2_pos3},
//                {g2_riga3_pos1, g2_riga3_pos2},
//                {g2_riga4_pos1, g2_riga4_pos2, g2_riga4_pos3},
//                {g2_riga5_pos1, g2_riga5_pos2},
//                {g3_riga2_pos1, g3_riga2_pos2, g3_riga2_pos3},
//                {g3_riga3_pos1, g3_riga3_pos2},
//                {g3_riga4_pos1, g3_riga4_pos2, g3_riga4_pos3},
//                {g3_riga5_pos1, g3_riga5_pos2}};
//
//        if (i >= 0 && i < campoGioco.length && j >= 0 && j < campoGioco[i].length) {
//            System.out.println("Campo gioco: "+campoGioco[i][j]);
//            return campoGioco[i][j];
//        } else {
//            System.out.println(i + " " + j);
//            System.err.println("Indice posizione non valido.");
//            return null;
//        }
//    }
//       public void handleScartare() {
//        if (haPescato && cartaIngrandita != null) {
//                // Verifica se la carta ingrandita appartiene alla mano del giocatore corrente
//                ImageView[] manoGiocatoreCorrente = getManoGiocatoreCorrente();
//               if(Mazzo.mazzoRimescolato == true) {
//                   carteScartate.clear();
//                   Mazzo.mazzoRimescolato = false;
//                   System.out.println("pila di carte scartate ripulita");
//               }
//                for (ImageView carta : manoGiocatoreCorrente) {
//                    if (carta == cartaIngrandita) {
//                        // Rimuovi l'immagine dalla carta selezionata solo se è nella mano del giocatore corrente e la aggiunge alla pila carteScartate
//                        Carta cartaScartata = carteAssociations.get(carta);
//                        carteScartate.push(cartaScartata);
//                        mazzo.setCarteScartate(carteScartate);
//                        cartaIngrandita.setImage(null);
//                        cartaIngrandita = null;
//                        break; // Esci dal ciclo una volta gestita la carta
//                    }
//                }
//            // Passa al giocatore successivo
//            passaAlProssimoGiocatore();
//        }
//    }
//
//    private void passaAlProssimoGiocatore() {
//        buttonPesca.setVisible(true);
//        buttonGiocare.setVisible(false);
//        buttonScartare.setVisible(false);
//        // Incrementa l'indice del giocatore corrente e verifica se è necessario tornare al primo giocatore
//        giocatoreCorrenteIndex = (giocatoreCorrenteIndex + 1) % 3;// listaGiocatoriPartita.size();
//
//        haPescato = false; // Resetta il flag dopo che il giocatore ha giocato o scartato una carta
//    }
//
//
//    // Metodo per ottenere la mano del giocatore corrente utilizzando l'indice del giocatore
//    private ImageView[] getManoGiocatoreCorrente() {
//        switch (giocatoreCorrenteIndex) {
//            case 0:
//                return new ImageView[]{g1_riga1_pos1, g1_riga1_pos2, g1_riga1_pos3};
//            case 1:
//                return new ImageView[]{g2_riga1_pos1, g2_riga1_pos2, g2_riga1_pos3};
//            case 2:
//                return new ImageView[]{g3_riga1_pos1, g3_riga1_pos2, g3_riga1_pos3};
//            default:
//                return new ImageView[]{};
//        }
//    }
//
//
//    //metodo per rimettere la carta selezionata precedentemente a grandezza naturale
//    private void resetOtherCards(ImageView currentCard) {
//        for (ImageView card : cardStates.keySet()) {
//            if (card != currentCard && cardStates.get(card)) {
//                card.setFitWidth(card.getFitWidth() / 1.2);
//                card.setFitHeight(card.getFitHeight() / 1.2);
//                cardStates.put(card, false);
//            }
//        }
//    }
//    public boolean isRigaCompleta(int giocatoreCorrenteIndex, int livelloCorrente) {
//        // Ottieni la riga corrente del campo di gioco del giocatore corrente
//        ImageView[] rigaLivelloCorrente = getRigaLivelloCorrente(giocatoreCorrenteIndex, livelloCorrente);
//
//        // Conta il numero di ImageView nulle nella riga corrente
//        int conteggioNulle = 0;
//        for (ImageView carta : rigaLivelloCorrente) {
//            CartaInvisibile cartaInvisibile = carteAssociationsInv.get(carta);
//            if (cartaInvisibile != null) {
//                conteggioNulle++;
//            }
//        }
//
//
//        // Se tutte le ImageView nella riga corrente sono nulle, la riga è completa
//        if (conteggioNulle == 0)
//            return true;
//        else
//            return false;
//    }
//
//    private ImageView[] getRigaLivelloCorrente(int giocatoreCorrenteIndex, int livelloCorrente) {
//        ImageView[][] campoGiocoGiocatoreCorrente = null;
//
//        // Determina il campo di gioco del giocatore corrente in base all'indice del giocatore
//        switch (giocatoreCorrenteIndex) {
//            case 0:
//                campoGiocoGiocatoreCorrente = new ImageView[][] {
//                        {g1_riga2_pos1, g1_riga2_pos2, g1_riga2_pos3},
//                        {g1_riga3_pos1, g1_riga3_pos2},
//                        {g1_riga4_pos1, g1_riga4_pos2, g1_riga4_pos3},
//                        {g1_riga5_pos1, g1_riga5_pos2}
//                };
//                break;
//            case 1:
//                campoGiocoGiocatoreCorrente = new ImageView[][] {
//                        {g2_riga2_pos1, g2_riga2_pos2, g2_riga2_pos3},
//                        {g2_riga3_pos1, g2_riga3_pos2},
//                        {g2_riga4_pos1, g2_riga4_pos2, g2_riga4_pos3},
//                        {g2_riga5_pos1, g2_riga5_pos2}
//                };
//                break;
//            case 2:
//                campoGiocoGiocatoreCorrente = new ImageView[][] {
//                        {g3_riga2_pos1, g3_riga2_pos2, g3_riga2_pos3},
//                        {g3_riga3_pos1, g3_riga3_pos2},
//                        {g3_riga4_pos1, g3_riga4_pos2, g3_riga4_pos3},
//                        {g3_riga5_pos1, g3_riga5_pos2}
//                };
//                break;
//            default:
//                System.err.println("Indice giocatore non valido.");
//                return new ImageView[0];
//        }
//
//        // Controlla se il livello corrente è valido
//        if (livelloCorrente >= 0 && livelloCorrente < campoGiocoGiocatoreCorrente.length) {
//            return campoGiocoGiocatoreCorrente[livelloCorrente];
//
//
//        } else {
//            System.err.println("Livello non valido.");
//            return new ImageView[0];
//        }
//    }
//
//
//}





















package com.example.piantalapianta3;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import java.util.Stack;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.scene.Node;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;
import java.util.Arrays;
import java.nio.file.FileSystems;
import java.nio.file.Path;
public class CampoGiocoController implements Initializable {

    @FXML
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
    private Stack<Carta>carteScartate = new Stack<>();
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
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // Inizializza lo stato dei bottoni
        buttonPesca.setVisible(false); // Nascondi il pulsante "Pesca"
        buttonScartare.setVisible(false); // Nascondi il pulsante "Scartare"
        buttonGiocare.setVisible(false); // Nascondi il pulsante "Giocare"
        // Inizializza lo stato delle carte
        initializeCardStates();
        // Inizializza le carte invisibili
        initializeCarteInvisibili();
        giocatore1.setText("Thomas");
        giocatore2.setText("Giacomo");
        giocatore3.setText("Lorenzo");
    }

    private Giocatore getGiocatoreCorrente() {
        return listaGiocatoriPartita.get(giocatoreCorrenteIndex);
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

    public void handleiniziaPartita() {
        mazzo = new Mazzo(); // Inizializza il mazzo

        // Distribuisci 2 carte casuali ad ogni giocatore
        distribuisciCarte(g1_riga1_pos1, g1_riga1_pos2, g1_riga1_pos3);
        distribuisciCarte(g2_riga1_pos1, g2_riga1_pos2, g2_riga1_pos3);
        distribuisciCarte(g3_riga1_pos1, g3_riga1_pos2, g3_riga1_pos3);
        handleButtonInizia.setVisible(false);
        buttonPesca.setVisible(true); // Mostra il pulsante "Pesca"
        // Imposta il primo giocatore come giocatore corrente
        giocatoreCorrenteIndex = 0;
    }

    private void initializeCarteInvisibili() {

        CartaInvisibile[][] carteInvisibili = new CartaInvisibile[][]{
                {new CartaInvisibile("SEME"), new CartaInvisibile("PALA"), new CartaInvisibile("ACQUA")},
                {new CartaInvisibile("LUCE"), new CartaInvisibile("ACQUA")},
                {new CartaInvisibile("LUCE"), new CartaInvisibile("FERTILIZZANTE"), new CartaInvisibile("ACQUA")},
                {new CartaInvisibile("CESOIE"), new CartaInvisibile("CASSA")},
                {new CartaInvisibile("SEME"), new CartaInvisibile("PALA"), new CartaInvisibile("ACQUA")},
                {new CartaInvisibile("LUCE"), new CartaInvisibile("ACQUA")},
                {new CartaInvisibile("LUCE"), new CartaInvisibile("FERTILIZZANTE"), new CartaInvisibile("ACQUA")},
                {new CartaInvisibile("CESOIE"), new CartaInvisibile("CASSA")},
                {new CartaInvisibile("SEME"), new CartaInvisibile("PALA"), new CartaInvisibile("ACQUA")},
                {new CartaInvisibile("LUCE"), new CartaInvisibile("ACQUA")},
                {new CartaInvisibile("LUCE"), new CartaInvisibile("FERTILIZZANTE"), new CartaInvisibile("ACQUA")},
                {new CartaInvisibile("CESOIE"), new CartaInvisibile("CASSA")}
        };

        for (int i = 0; i < carteInvisibili.length; i++) {
            for (int j = 0; j < carteInvisibili[i].length; j++) {
                CartaInvisibile cartaInvisibile = carteInvisibili[i][j];
                String nomeCartaInvisibile = cartaInvisibile.getId();
                // Aggiungi l'associazione solo se il nome della carta non è vuoto
                if (!nomeCartaInvisibile.isEmpty()) {
                    // Trova l'ImageView corrispondente alla carta invisibile
                    ImageView cartaView = getPosizioneCarta(i, j);
                    System.out.println(nomeCartaInvisibile);
                    System.out.println(i+ " " +j);
                    // Aggiungi l'associazione nella HashMap
                    carteAssociationsInv.put(cartaView, cartaInvisibile);
                }
            }
        }
    }

    private void distribuisciCarte(ImageView carta1, ImageView carta2, ImageView carta3) {
        // Pesca due carte dal mazzo
        Carta cartaCasuale1 = mazzo.pesca();
        Carta cartaCasuale2 = mazzo.pesca();

        // Assegna le immagini delle carte ai ImageView
        if (cartaCasuale1 != null) {
            carta1.setImage(cartaCasuale1.getImageView().getImage());
            carteAssociations.put(carta1, cartaCasuale1); // Aggiungi l'associazione
        }
        if (cartaCasuale2 != null) {
            carta2.setImage(cartaCasuale2.getImageView().getImage());
            carteAssociations.put(carta2, cartaCasuale2); // Aggiungi l'associazione
        }
    }

    public ImageView trovaPosizioneLibera(String nomeCarta, int giocatoreCorrenteIndex) {
        ImageView[][] campoGiocoGiocatoreCorrente = null;
        switch (giocatoreCorrenteIndex) {
            case 0:
                campoGiocoGiocatoreCorrente = new ImageView[][] {
                        {g1_riga2_pos1, g1_riga2_pos2, g1_riga2_pos3},
                        {g1_riga3_pos1, g1_riga3_pos2},
                        {g1_riga4_pos1, g1_riga4_pos2, g1_riga4_pos3},
                        {g1_riga5_pos1, g1_riga5_pos2}
                };
                break;
            case 1:
                campoGiocoGiocatoreCorrente = new ImageView[][] {
                        {g2_riga2_pos1, g2_riga2_pos2, g2_riga2_pos3},
                        {g2_riga3_pos1, g2_riga3_pos2},
                        {g2_riga4_pos1, g2_riga4_pos2, g2_riga4_pos3},
                        {g2_riga5_pos1, g2_riga5_pos2}
                };
                break;
            case 2:
                campoGiocoGiocatoreCorrente = new ImageView[][] {
                        {g3_riga2_pos1, g3_riga2_pos2, g3_riga2_pos3},
                        {g3_riga3_pos1, g3_riga3_pos2},
                        {g3_riga4_pos1, g3_riga4_pos2, g3_riga4_pos3},
                        {g3_riga5_pos1, g3_riga5_pos2}
                };
                break;
            default:
                System.err.println("Turno non valido.");
                return null;
        }
        int livelloCorrente=0;

        while (livelloCorrente < campoGiocoGiocatoreCorrente.length) {
            boolean rigaCompleta = isRigaCompleta(giocatoreCorrenteIndex, livelloCorrente);
            System.out.println(rigaCompleta);
            if (!rigaCompleta) {
                // Se la riga del livello corrente non è completa, cerca la posizione libera in questo livello
                for (int j = 0; j < campoGiocoGiocatoreCorrente[livelloCorrente].length; j++) {
                    ImageView carta = campoGiocoGiocatoreCorrente[livelloCorrente][j];
                    String nomeCartaInvisibile = determinaNomeCartaINVISIBILI(carta);
                    if (nomeCarta.equals(nomeCartaInvisibile)) {
                        return carta; // Restituisce l'ImageView della carta trovata
                    }
                }
                // Se non trova una posizione libera nel livello corrente, esci dal ciclo
                break;

            }
            else {
                // Se la riga del livello corrente è completa, passa al livello successivo
                livelloCorrente++;
                System.out.println("sei a livello: "+livelloCorrente);
            }
        }
        return null; // Nessuna posizione libera trovata o nomeCarta è null
    }


    private String determinaNomeCartaINVISIBILI(ImageView cartaImageView) {
        // Ottieni l'istanza di Carta associata all'ImageView
        CartaInvisibile carta = carteAssociationsInv.get(cartaImageView);
        if (carta != null) {
            // Se l'istanza di Carta è presente, ottieni il nome della carta
            System.out.println(carta.getId());
            return carta.getId();
        } else {
            // Gestisci il caso in cui non ci sia nessuna istanza di Carta associata
            System.out.println("posizione già occupata");
            return "Nome non disponibile";
        }
    }


    // Metodo per determinare il nome della carta basandosi sull'immagine della carta
    private String determinaNomeCarta(ImageView cartaImageView) {
        // Ottieni l'istanza di Carta associata all'ImageView
        Carta carta = carteAssociations.get(cartaImageView);
        if (carta != null) {
            // Se l'istanza di Carta è presente, ottieni il nome della carta
            return carta.getId();
        } else {
            // Gestisci il caso in cui non ci sia nessuna istanza di Carta associata
            return "Nome non disponibile";
        }
    }


    public void handleButtonPesca() {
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
    }

    @FXML
    private void handleCardClicked(MouseEvent event) {
        ImageView card = (ImageView) event.getSource();
        // Ottieni la mano del giocatore corrente utilizzando l'indice
        ImageView[] manoGiocatoreCorrente = getManoGiocatoreCorrente();
        // Controlla se la carta cliccata è nella mano del giocatore corrente
        for (ImageView carta : manoGiocatoreCorrente) {
            if (carta == card) {
                Boolean isEnlarged = cardStates.getOrDefault(card, false);
                if (!isEnlarged) {
                    card.setFitWidth(card.getFitWidth() * 1.2);
                    card.setFitHeight(card.getFitHeight() * 1.2);
                    cardStates.put(card, true);
                    resetOtherCards(card);
                    cartaIngrandita = card; // Memorizza la carta attualmente ingrandita

                    System.out.println("Nome della carta selezionata: " + determinaNomeCarta(cartaIngrandita));
                }
                break;
            }
        }
    }
    /*In questo modo, quando una carta viene ingrandita, memorizziamo il riferimento
     a quella carta nella variabile cartaIngrandita. Quando si clicca su "Scartare",
     controlliamo se questa variabile non è nulla, il che significa che una carta
     è stata ingrandita. Se è così, rimuoviamo l'immagine dalla carta selezionata
     e impostiamo cartaIngrandita su null. Questo assicura che solo la carta attualmente
      ingrandita venga rimossa quando si clicca su "Scartare". */



    // Metodo per gestire il gioco di una carta
    public void handleGiocare() {
        if (haPescato && cartaIngrandita != null) {
            ImageView cartaDaGiocare = null;
            for (ImageView carta : getManoGiocatoreCorrente()) {
                if (carta == cartaIngrandita) {
                    cartaDaGiocare = carta;
                    break;
                }
            }
            if (cartaDaGiocare != null) {
                String nomeCartaDaGiocare = determinaNomeCarta(cartaDaGiocare);
                if (nomeCartaDaGiocare != null) {
                    // Trova la posizione libera nel campo del giocatore corrente
                    ImageView posizioneLibera = trovaPosizioneLibera(nomeCartaDaGiocare, giocatoreCorrenteIndex);
                    if (posizioneLibera != null) {
                        // Imposta l'immagine della carta da giocare nella posizione libera
                        posizioneLibera.setImage(cartaDaGiocare.getImage());
                        // Rimuovi l'associazione della carta dalla mano del giocatore corrente
                        carteAssociations.remove(cartaDaGiocare);
                        // Rimuovi l'associazione della carta invisibile sostituita dalla mappa
                        carteAssociationsInv.remove(posizioneLibera);// Memorizza l'associazione della carta giocata nel campo del giocatore corrente
                        //  carteGiocatoreCorrenteAssociations.put(cartaPosizioneLibera, carteAssociations.get(cartaDaGiocare));
                        //IMPORTANTE SE SERVE RIMETTI                   //  carteGiocatoreCorrenteAssociations.put(posizioneLibera, carteAssociations.get(cartaDaGiocare));
                        // Rimuovi l'immagine della carta giocata dalla mano del giocatore corrente
                        cartaDaGiocare.setImage(null);
                        // Passa al prossimo giocatore
                        passaAlProssimoGiocatore();
                    } else {
                        System.err.println("Nessuna posizione libera trovata per la carta " + nomeCartaDaGiocare);
                    }
                } else {
                    System.err.println("Il nome della carta è null. Assicurati che determinaNomeCarta() restituisca un valore non null.");
                }
            }
        } else {
            System.err.println("Il giocatore non ha pescato una carta o non è stata selezionata alcuna carta.");
        }
    }




      /*  if (nomeCarta != null) {
            for (int i = 0; i < campoGiocoGiocatoreCorrente.length; i++) {
                boolean rigaCompleta = isRigaCompleta(giocatoreCorrenteIndex, i);
                while(rigaCompleta)
                    i++;
                    for (int j = 0; j < campoGiocoGiocatoreCorrente[i].length; j++) {
                        ImageView carta = campoGiocoGiocatoreCorrente[i][j];
                        System.out.println(carta);
                        String nomeCartaInvisibile = determinaNomeCartaINVISIBILI(carta);
                        System.out.println(nomeCartaInvisibile);
                        System.out.println(i + " " + j);
                        if (nomeCarta.equals(nomeCartaInvisibile)) {
                            return carta; // Restituisce l'ImageView della carta trovata
                        }
                    }
                }
            }
        return null; // Nessuna posizione libera trovata o nomeCarta è null
    }*/

    private ImageView getPosizioneCarta( int i, int j) {
        // Restituisce l'ImageView corrispondente alla posizione specificata del giocatore specificato
        ImageView[][] campoGioco = null;
        //   switch (giocatoreIndex) {
        //     case 0:
        campoGioco= new ImageView[][]{
                {g1_riga2_pos1, g1_riga2_pos2, g1_riga2_pos3},
                {g1_riga3_pos1, g1_riga3_pos2},
                {g1_riga4_pos1, g1_riga4_pos2, g1_riga4_pos3},
                {g1_riga5_pos1, g1_riga5_pos2},
                {g2_riga2_pos1, g2_riga2_pos2, g2_riga2_pos3},
                {g2_riga3_pos1, g2_riga3_pos2},
                {g2_riga4_pos1, g2_riga4_pos2, g2_riga4_pos3},
                {g2_riga5_pos1, g2_riga5_pos2},
                {g3_riga2_pos1, g3_riga2_pos2, g3_riga2_pos3},
                {g3_riga3_pos1, g3_riga3_pos2},
                {g3_riga4_pos1, g3_riga4_pos2, g3_riga4_pos3},
                {g3_riga5_pos1, g3_riga5_pos2}};

        if (i >= 0 && i < campoGioco.length && j >= 0 && j < campoGioco[i].length) {
            System.out.println("Campo gioco: "+campoGioco[i][j]);
            return campoGioco[i][j];
        } else {
            System.out.println(i + " " + j);
            System.err.println("Indice posizione non valido.");
            return null;
        }
    }
    public void handleScartare() {
        if (haPescato && cartaIngrandita != null) {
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


    // Metodo per ottenere la mano del giocatore corrente utilizzando l'indice del giocatore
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
    public boolean isRigaCompleta(int giocatoreCorrenteIndex, int livelloCorrente) {
        // Ottieni la riga corrente del campo di gioco del giocatore corrente
        ImageView[] rigaLivelloCorrente = getRigaLivelloCorrente(giocatoreCorrenteIndex, livelloCorrente);

        // Conta il numero di ImageView nulle nella riga corrente
        int conteggioNulle = 0;
        for (ImageView carta : rigaLivelloCorrente) {
            CartaInvisibile cartaInvisibile = carteAssociationsInv.get(carta);
            if (cartaInvisibile != null) {
                conteggioNulle++;
            }
        }


        // Se tutte le ImageView nella riga corrente sono nulle, la riga è completa
        if (conteggioNulle == 0)
            return true;
        else
            return false;
    }

    private ImageView[] getRigaLivelloCorrente(int giocatoreCorrenteIndex, int livelloCorrente) {
        ImageView[][] campoGiocoGiocatoreCorrente = null;

        // Determina il campo di gioco del giocatore corrente in base all'indice del giocatore
        switch (giocatoreCorrenteIndex) {
            case 0:
                campoGiocoGiocatoreCorrente = new ImageView[][] {
                        {g1_riga2_pos1, g1_riga2_pos2, g1_riga2_pos3},
                        {g1_riga3_pos1, g1_riga3_pos2},
                        {g1_riga4_pos1, g1_riga4_pos2, g1_riga4_pos3},
                        {g1_riga5_pos1, g1_riga5_pos2}
                };
                break;
            case 1:
                campoGiocoGiocatoreCorrente = new ImageView[][] {
                        {g2_riga2_pos1, g2_riga2_pos2, g2_riga2_pos3},
                        {g2_riga3_pos1, g2_riga3_pos2},
                        {g2_riga4_pos1, g2_riga4_pos2, g2_riga4_pos3},
                        {g2_riga5_pos1, g2_riga5_pos2}
                };
                break;
            case 2:
                campoGiocoGiocatoreCorrente = new ImageView[][] {
                        {g3_riga2_pos1, g3_riga2_pos2, g3_riga2_pos3},
                        {g3_riga3_pos1, g3_riga3_pos2},
                        {g3_riga4_pos1, g3_riga4_pos2, g3_riga4_pos3},
                        {g3_riga5_pos1, g3_riga5_pos2}
                };
                break;
            default:
                System.err.println("Indice giocatore non valido.");
                return new ImageView[0];
        }

        // Controlla se il livello corrente è valido
        if (livelloCorrente >= 0 && livelloCorrente < campoGiocoGiocatoreCorrente.length) {
            return campoGiocoGiocatoreCorrente[livelloCorrente];


        } else {
            System.err.println("Livello non valido.");
            return new ImageView[0];
        }
    }

    public void controllaVittoria() {
        // Ottieni la matrice del campo di gioco del giocatore corrente
        ImageView[][] campoGiocoGiocatoreCorrente = getCampoGiocoCorrente(giocatoreCorrenteIndex);

        // Controlla se tutte le ImageView nel campo di gioco del giocatore corrente sono state completate
        boolean campoCompleto = true;
        for (ImageView[] riga : campoGiocoGiocatoreCorrente) {
            for (ImageView carta : riga) {
                // Se anche una delle ImageView è vuota, il campo non è completo
                if (carta.getImage() == null) {
                    campoCompleto = false;
                    break;
                }
            }
            if (!campoCompleto) {
                break;
            }
        }

        // Se il campo è completo, abbiamo un vincitore
        if (campoCompleto) {
            // Ottieni il nome del giocatore corrente
            String nomeGiocatore = "THOMAS";
            System.out.println("Il giocatore " + nomeGiocatore + " ha vinto!");

            // Interrompi il gioco
            interrompiGioco();
        }
    }

    private void interrompiGioco() {
        // Aggiungi qui la logica per interrompere il gioco
        // Ad esempio, puoi disabilitare le interazioni dell'utente o visualizzare un messaggio di vittoria
    }

    private ImageView[][] getCampoGiocoCorrente(int giocatoreCorrenteIndex) {
        ImageView[][] campoGiocoGiocatoreCorrente = null;

        // Determina il campo di gioco del giocatore corrente in base all'indice del giocatore
        switch (giocatoreCorrenteIndex) {
            case 0:
                campoGiocoGiocatoreCorrente = new ImageView[][] {
                        {g1_riga2_pos1, g1_riga2_pos2, g1_riga2_pos3},
                        {g1_riga3_pos1, g1_riga3_pos2},
                        {g1_riga4_pos1, g1_riga4_pos2, g1_riga4_pos3},
                        {g1_riga5_pos1, g1_riga5_pos2}
                };
                break;
            case 1:
                campoGiocoGiocatoreCorrente = new ImageView[][] {
                        {g2_riga2_pos1, g2_riga2_pos2, g2_riga2_pos3},
                        {g2_riga3_pos1, g2_riga3_pos2},
                        {g2_riga4_pos1, g2_riga4_pos2, g2_riga4_pos3},
                        {g2_riga5_pos1, g2_riga5_pos2}
                };
                break;
            case 2:
                campoGiocoGiocatoreCorrente = new ImageView[][] {
                        {g3_riga2_pos1, g3_riga2_pos2, g3_riga2_pos3},
                        {g3_riga3_pos1, g3_riga3_pos2},
                        {g3_riga4_pos1, g3_riga4_pos2, g3_riga4_pos3},
                        {g3_riga5_pos1, g3_riga5_pos2}
                };
                break;
            default:
                System.err.println("Indice giocatore non valido.");
                return new ImageView[0][0]; // Ritorna una matrice vuota in caso di errore
        }

        return campoGiocoGiocatoreCorrente;
    }




}