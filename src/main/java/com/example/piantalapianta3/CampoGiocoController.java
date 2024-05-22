package com.example.piantalapianta3;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.io.*;
import java.util.*;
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
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;

public class CampoGiocoController implements Initializable {
    @FXML
    private ImageView mazzoCarte;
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
    public Button buttonSalva;
    private Mazzo mazzo = new Mazzo(); //inizializza il mazzo
    private Stack<Carta> carteScartate = new Stack<>();
    private List<Giocatore> listaGiocatoriPartita; // Lista dei nomi dei giocatori
    private static int giocatoreCorrenteIndex = 0; // Indice del giocatore corrente nella lista dei giocatori
    private ImageView cartaIngrandita = null;
    private boolean haPescato = false; // Flag per indicare se il giocatore ha già pescato durante il suo turno
    private Carta Megaboost;
    // private Map<Image, String> nomeCarte = new HashMap<>();
    //
    // associa un bolean in base se è selezionata o meno
    private Map<ImageView, Boolean> cardStates = new HashMap<>();
    //Associa ad ogni posizione Oggetto Carta
    private Map<ImageView, Carta> carteAssociations = new HashMap<>();
    //private Map<ImageView, Carta> carteGiocatoreCorrenteAssociations = new HashMap<>();
    private Map<ImageView, CartaInvisibile> carteAssociationsInv = new HashMap<>();

 //  private static String codiceTorneo;
    @FXML
    private Label giocatore1;
    @FXML
    private Label giocatore2;
    @FXML
    private Label giocatore3;
    @FXML
    private Label codicePartita;
    
    private static boolean finish;

    private String codice_partita = AccessoGiocatoriController.getCodice_della_partita();
    private String codice_partita_caricata;
    private Partecipante vincitore;
    private static List<Partecipante> listaGiocatoriCampoGioco;
    //private static int indiceModalitaPartita = SceltaModalitaPartiteController.getIndice();
    public static int indiceModalitaPartita;
    private Carta retroCarte = new Carta("RETROCARTE");
    private int cambiaCarteIndex = 0;
    private int nonGiocata;
    private boolean puoiToccare = true;

    private static String codice_partita_torneo;
    private String openedBy;

    public static String getGiocatoreVincente() {
         finish=true;
        return listaGiocatoriCampoGioco.get(giocatoreCorrenteIndex).getUsername();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        buttonSalva.setVisible(false);
        System.out.println(indiceModalitaPartita);
        finish=false;
        if (indiceModalitaPartita == 0){
            if (codice_partita.startsWith("PC"))
                initializePartitaClassica();
            else if (codice_partita.startsWith("T"))
                    initializePartitaTorneo();
            }
        else if (indiceModalitaPartita == 1 || indiceModalitaPartita == 2) {
            System.out.println("indice e' " + indiceModalitaPartita);
            initializeCaricaPartita();

        }
    }

    public void initializePartitaClassica() {
        listaGiocatoriCampoGioco = AccessoGiocatoriController.getlistaGiocatoriPartita2();
        //Inizializza lo stato dei bottoni
        
        buttonPesca.setVisible(false); // Nascondi il pulsante "Pesca"
        buttonScartare.setVisible(false); // Nascondi il pulsante "Scartare"
        buttonGiocare.setVisible(false); // Nascondi il pulsante "giocare"
        // pulsante "Giocare"
        // Inizializza lo stato delle carte
        initializeCardStates();
        // Inizializza le carte invisibili
        initializeCarteInvisibili();

        System.out.println("numero elementi lista dei giocatori del campo gioco = " + listaGiocatoriCampoGioco.size());
        giocatore1.setText(listaGiocatoriCampoGioco.get(0).getUsername());
        giocatore2.setText(listaGiocatoriCampoGioco.get(1).getUsername());
        giocatore3.setText(listaGiocatoriCampoGioco.get(2).getUsername());
        codicePartita.setText(codice_partita);
    }

    public void initializeCaricaPartita() {
        buttonSalva.setVisible(true);
        //if("CaricaPartitaController".equals(openedBy)) {
        if(indiceModalitaPartita==1){
            System.out.println("entrato da caricapartita");
            listaGiocatoriCampoGioco = CaricaPartitaController.getlistaGiocatoriPartita2();
            codice_partita_caricata=CaricaPartitaController.getCodice_della_partita();
        }
        //else if("ModTorneoController".equals(openedBy)){
        else if(indiceModalitaPartita==2){
            System.out.println("entrato da ModTorneo");
            listaGiocatoriCampoGioco=ModTorneoController.getlistaGiocatoriPartita2();
            codice_partita_caricata=ModTorneoController.getCodicePartitaTorneo();
        }
        initializeCarteInvisibili();
        handleButtonInizia.setVisible(false);
        buttonPesca.setVisible(true);
        buttonGiocare.setVisible(false);
        buttonScartare.setVisible(false);
        System.out.println("numero elementi lista dei giocatori del campo gioco = " + listaGiocatoriCampoGioco.size());
        giocatore1.setText(listaGiocatoriCampoGioco.get(0).getUsername());
        giocatore2.setText(listaGiocatoriCampoGioco.get(1).getUsername());
        giocatore3.setText(listaGiocatoriCampoGioco.get(2).getUsername());
        codicePartita.setText(codice_partita_caricata);
        String fileName = codice_partita_caricata + ".txt";
        System.out.println(fileName);
        //String fileName = "PS676UC.txt";
        ImageView[] arrayManoGiocatori=new ImageView[]{
                g1_riga1_pos1, g1_riga1_pos2, g1_riga1_pos3,
                g2_riga1_pos1, g2_riga1_pos2, g2_riga1_pos3,
                g3_riga1_pos1,g3_riga1_pos2,g3_riga1_pos3};
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            br.readLine();
            br.readLine();
            br.readLine();
            String riga;
            Carta carta;
            for(int i=0;i<9;i++){
                riga=br.readLine();
                if(riga.equals("Nome non disponibile")){
                    System.out.println("posizione vuota");
                }
                else {
                    carta = new Carta(riga);
                    System.out.println(riga);
                    carteAssociations.put(arrayManoGiocatori[i], carta);
                    arrayManoGiocatori[i].setImage(carta.getImageView().getImage());
                }
            }
            ImageView[] arrayCampo=new ImageView[]{
                    g1_riga2_pos1, g1_riga2_pos2, g1_riga2_pos3,
                    g1_riga3_pos1,g1_riga3_pos2,
                    g1_riga4_pos1,g1_riga4_pos2,g1_riga4_pos3,
                    g1_riga5_pos1,g1_riga5_pos2,
                    g2_riga2_pos1, g2_riga2_pos2, g2_riga2_pos3,
                    g2_riga3_pos1,g2_riga3_pos2,
                    g2_riga4_pos1,g2_riga4_pos2,g2_riga4_pos3,
                    g2_riga5_pos1, g2_riga5_pos2,
                    g3_riga2_pos1,g3_riga2_pos2,g3_riga2_pos3,
                    g3_riga3_pos1,g3_riga3_pos2,
                    g3_riga4_pos1,g3_riga4_pos2,g3_riga4_pos3,
                    g3_riga5_pos1,g3_riga5_pos2};


            ImageView posizione = null;
            for(int i = 0; i<30; i++){
                riga = br.readLine();
                if(!riga.equals("INVISIBILE")) {
                    System.out.println(riga);
                    carta = new Carta(riga);

                    arrayCampo[i].setImage(carta.getImageView().getImage());
                    carteAssociations.put(arrayCampo[i], carta);
                    // Rimuovi l'associazione della carta invisibile sostituita dalla mappa
                    carteAssociationsInv.remove(arrayCampo[i]);
                }

            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        gestisciVisibilitaCarte(0);
        mazzo.pulisci();
        mazzo.aggiungi(fileName);
        caricaCarteScartate(fileName);
        giocatoreCorrenteIndex = 0;
        if (listaGiocatoriCampoGioco.get(giocatoreCorrenteIndex) instanceof BOT) {
            BOT bot = (BOT) listaGiocatoriCampoGioco.get(giocatoreCorrenteIndex);
            GiocaBot(bot);
        }
    }

    public void initializePartitaTorneo() {

        codice_partita_torneo=ModTorneoController.getCodicePartitaTorneo();
        System.out.println(codice_partita_torneo);
        System.out.println("ENTRATO IN INITIALIZETORNEO");
        listaGiocatoriCampoGioco= ModTorneoController.getlistaGiocatoriPartita2();
        try {
            System.out.println("entrato nel try");
            BufferedReader lettore = new BufferedReader(new FileReader(codice_partita_torneo+".txt"));
            System.out.println(codice_partita_torneo);
            String line;


            for(int i=0;i<4;i++) {
                line=lettore.readLine();
                switch (i) {
                    case 0:
                        codicePartita.setText(line);
                        break;
                    case 1:
                        giocatore1.setText(line);
                        break;
                    case 2:
                        giocatore2.setText(line);
                        break;
                    case 3:
                        giocatore3.setText(line);
                        break;
//                    case 4:
//                        codiceTorneo = line;
                    default:
                        System.out.println("ERRORE");

                }

            }
            lettore.close();
        }catch (IOException e) {
            throw new RuntimeException(e);
                }
        buttonPesca.setVisible(false); // Nascondi il pulsante "Pesca"
        buttonScartare.setVisible(false); // Nascondi il pulsante "Scartare"
        buttonGiocare.setVisible(false); // Nascondi il p
        // ulsante "Giocare"
        // Inizializza lo stato delle carte
        initializeCardStates();
        // Inizializza le carte invisibili
        initializeCarteInvisibili();
            }




//            public static String getCodiceTorneoIniziato(){
//        return codiceTorneo;
//            }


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
                    System.out.println(i + " " + j);
                    // Aggiungi l'associazione nella HashMap
                    carteAssociationsInv.put(cartaView, cartaInvisibile);
                }
            }
        }
    }


    @FXML
    public void handleRegole(ActionEvent event) {
        try {
            // Carica il file FXML della nuova schermata
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Regole.fxml"));
            Parent root = loader.load();
            // Configura la scena
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);

            // Chiudi la finestra corrente
//            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
//            currentStage.close();
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void handleiniziaPartita() {
        buttonSalva.setVisible(true);

        // Distribuisci 2 carte casuali ad ogni giocatore
        distribuisciCarte(g1_riga1_pos1, g1_riga1_pos2, g1_riga1_pos3);
        distribuisciCarte(g2_riga1_pos1, g2_riga1_pos2, g2_riga1_pos3);
        distribuisciCarte(g3_riga1_pos1, g3_riga1_pos2, g3_riga1_pos3);
        gestisciVisibilitaCarte(0);
        handleButtonInizia.setVisible(false);
        buttonPesca.setVisible(true); // Mostra il pulsante "Pesca"
        // Imposta il primo giocatore come giocatore corrente
        giocatoreCorrenteIndex = 0;
        if (listaGiocatoriCampoGioco.get(giocatoreCorrenteIndex) instanceof BOT) {  // ?
            BOT bot = (BOT) listaGiocatoriCampoGioco.get(giocatoreCorrenteIndex);
            GiocaBot(bot);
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
        if (puoiToccare == true) {
            // card rappresenta la carta che seleziona utente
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
        } else System.out.println("NON TOCCARE");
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
                    ImageView posizioneLibera = trovaPosizioneLibera(nomeCartaDaGiocare, giocatoreCorrenteIndex, cartaDaGiocare);
                    if (posizioneLibera != null) {

                        // Imposta l'immagine della carta da giocare nella posizione libera
                        posizioneLibera.setImage(cartaDaGiocare.getImage());
                        Carta cartaDaMemorizzare = carteAssociations.get(posizioneLibera);
                        // Rimuovi l'associazione della carta dalla mano del giocatore corrente
                        carteAssociations.remove(cartaDaGiocare);
                        carteAssociations.put(posizioneLibera, cartaDaMemorizzare);
                        // Rimuovi l'associazione della carta invisibile sostituita dalla mappa
                        carteAssociationsInv.remove(posizioneLibera);// Memorizza l'associazione della carta giocata nel campo del giocatore corrente

                        //  carteGiocatoreCorrenteAssociations.put(cartaPosizioneLibera, carteAssociations.get(cartaDaGiocare));
                        //IMPORTANTE SE SERVE RIMETTI                   //  carteGiocatoreCorrenteAssociations.put(posizioneLibera, carteAssociations.get(cartaDaGiocare));
                        // Rimuovi l'immagine della carta giocata dalla mano del giocatore corrente
                        cartaDaGiocare.setImage(null);

                        if (isRigaCompleta(giocatoreCorrenteIndex, 3)) {
                            getGiocatoreVincente();
                            partitaFinita();
                        } else {
                            // Passa al prossimo giocatore
                            passaAlProssimoGiocatore();
                        }
                    } else {
                        System.err.println("Nessuna posizione libera trovata per la carta " + nomeCartaDaGiocare);
                        nonGiocata++;
                    }
                }
            } else {
                System.err.println("Il nome della carta è null. Assicurati che determinaNomeCarta() restituisca un valore non null.");
            }
        } else {
            System.err.println("Il giocatore non ha pescato una carta o non è stata selezionata alcuna carta.");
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


    private String determinaNomeCartaINVISIBILI(ImageView cartaImageView) {
        // Ottieni l'istanza di Carta associata all'ImageView
        CartaInvisibile carta = carteAssociationsInv.get(cartaImageView);
        if (carta != null) {
            // Se l'istanza di Carta è presente, ottieni il nome della carta
            System.out.println(carta.getId());
            return carta.getId();
        } else {
            // Gestisci il caso in cui non ci sia nessuna istanza di Carta associata
            //  System.out.println("posizione già occupata");
            return "Nome non disponibile";
        }
    }

    public ImageView trovaPosizioneLibera(String nomeCarta, int giocatoreCorrenteIndex, ImageView cartaDaGiocare) {
        ImageView[][] campoGiocoGiocatoreCorrente = null;
        switch (giocatoreCorrenteIndex) {
            case 0:
                campoGiocoGiocatoreCorrente = new ImageView[][]{
                        {g1_riga2_pos1, g1_riga2_pos2, g1_riga2_pos3},
                        {g1_riga3_pos1, g1_riga3_pos2},
                        {g1_riga4_pos1, g1_riga4_pos2, g1_riga4_pos3},
                        {g1_riga5_pos1, g1_riga5_pos2}
                };
                break;
            case 1:
                campoGiocoGiocatoreCorrente = new ImageView[][]{
                        {g2_riga2_pos1, g2_riga2_pos2, g2_riga2_pos3},
                        {g2_riga3_pos1, g2_riga3_pos2},
                        {g2_riga4_pos1, g2_riga4_pos2, g2_riga4_pos3},
                        {g2_riga5_pos1, g2_riga5_pos2}
                };
                break;
            case 2:
                campoGiocoGiocatoreCorrente = new ImageView[][]{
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
        int livelloCorrente = 0;

        while (livelloCorrente < campoGiocoGiocatoreCorrente.length) {
            boolean rigaCompleta = isRigaCompleta(giocatoreCorrenteIndex, livelloCorrente);
            System.out.println(rigaCompleta);

            if (nomeCarta.equals("CAMBIACARTE")) {
                cambiaCarteIndex = 1;

                cartaIngrandita = getManoGiocatoreCorrente()[0];
                scartaLaCarta();
                cartaIngrandita = getManoGiocatoreCorrente()[1];
                scartaLaCarta();
                cartaIngrandita = getManoGiocatoreCorrente()[2];
                scartaLaCarta();

                Carta cartaPescata1 = mazzo.pesca();
                Carta cartaPescata2 = mazzo.pesca();


                getManoGiocatoreCorrente()[0].setImage(cartaPescata1.getImageView().getImage());
                carteAssociations.put(getManoGiocatoreCorrente()[0], cartaPescata1); // Aggiungi l'associazione
                getManoGiocatoreCorrente()[1].setImage(cartaPescata2.getImageView().getImage());
                carteAssociations.put(getManoGiocatoreCorrente()[1], cartaPescata2); // Aggiungi l'associazione

                cambiaCarteIndex = 0;
                //pescaDueCarte();
                passaAlProssimoGiocatore();
                return null;

            }else if (!rigaCompleta) {
                // Se la riga del livello corrente non è completa, cerca la posizione libera in questo livello
                for (int j = 0; j < campoGiocoGiocatoreCorrente[livelloCorrente].length; j++) {
                    ImageView carta = campoGiocoGiocatoreCorrente[livelloCorrente][j];
                    String nomeCartaInvisibile = determinaNomeCartaINVISIBILI(carta);
                    if (nomeCarta.equals(nomeCartaInvisibile)) {
                        return carta; // Restituisce l'ImageView della carta trovata
                    } else if (nomeCarta.equals("JOLLY") && nomeCartaInvisibile != "Nome non disponibile") {
                        return carta;
                    } else if (nomeCarta.equals("MEGABOOST") && nomeCartaInvisibile != "Nome non disponibile") {
                        ImageView[] rigaLivelloCorrente = getRigaLivelloCorrente(giocatoreCorrenteIndex, livelloCorrente);
                        for (ImageView cartaDaSostituire : rigaLivelloCorrente) {
                            cartaDaSostituire.setImage(cartaDaGiocare.getImage());
                            // Rimuovi l'associazione della carta invisibile sostituita dalla mappa
                            carteAssociationsInv.remove(cartaDaSostituire);

                        }
                        // Rimuovi l'immagine della carta giocata dalla mano del giocatore corrente
                        cartaDaGiocare.setImage(null);
                        carteAssociations.remove(cartaDaGiocare);
                        if (isRigaCompleta(giocatoreCorrenteIndex, 3)) {
                            getGiocatoreVincente();
                            partitaFinita();
                        } else {
                            passaAlProssimoGiocatore();
                        }
                    }
                }
                // Se non trova una posizione libera nel livello corrente, esci dal ciclo
                break;

            } else {
                // Se la riga del livello corrente è completa, passa al livello successivo
                livelloCorrente++;
                // if (livelloCorrente == campoGiocoGiocatoreCorrente.length) {

                //}
                //System.out.println("sei a livello: "+livelloCorrente);
            }
        }
        return null; // Nessuna posizione libera trovata o nomeCarta è null
    }

    public void scartaLaCarta() {
        buttonScartare.fire();
    }

    public void pescaDueCarte() {
        buttonPesca.setVisible(true);
        buttonPesca.fire();
        buttonPesca.setVisible(true);
        buttonPesca.fire();
        passaAlProssimoGiocatore();
    }

    private ImageView getPosizioneCarta(int i, int j) {
        // Restituisce l'ImageView corrispondente alla posizione specificata del giocatore specificato
        // Questa implementazione dipenderà dalla tua struttura di dati e dalla rappresentazione delle carte nel campo di gioco
        ImageView[][] campoGioco = new ImageView[][]{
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
            System.out.println("Campo gioco: " + campoGioco[i][j]);
            return campoGioco[i][j];
        } else {
            System.out.println(i + " " + j);
            System.err.println("Indice posizione non valido.");
            return null;
        }
    }

    //Pulsante scarta
    public void handleScartare() {
        if (haPescato && cartaIngrandita != null) {
            // Verifica se la carta ingrandita appartiene alla mano del giocatore corrente
            ImageView[] manoGiocatoreCorrente = getManoGiocatoreCorrente();
            if (Mazzo.mazzoRimescolato == true) {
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
                    //carta.setImage(null);
                    carteAssociations.remove(cartaIngrandita);
                    cartaIngrandita = null;

                    break; // Esci dal ciclo una volta gestita la carta
                }
            }
            if (cambiaCarteIndex == 0)
                // Passa al giocatore successivo
                passaAlProssimoGiocatore();
        } else
            System.out.println("SELEZIONA CARTA DA SCARTARE");
    }

    //Passa il turno
    private void passaAlProssimoGiocatore() {
        if(!finish) {
            buttonPesca.setVisible(true);
            buttonGiocare.setVisible(false);
            buttonScartare.setVisible(false);
            resetOtherCards(cartaIngrandita);
            cartaIngrandita=null;
            // Incrementa l'indice del giocatore corrente e verifica se è necessario tornare al primo giocatore
            giocatoreCorrenteIndex = (giocatoreCorrenteIndex + 1) % 3;// listaGiocatoriPartita.size();
            gestisciVisibilitaCarte(giocatoreCorrenteIndex);
            //System.out.println(listaGiocatoriCampoGioco.get(giocatoreCorrenteIndex).getUsername());
            haPescato = false; // Resetta il flag dopo che il giocatore ha giocato o scartato una carta
            if (listaGiocatoriCampoGioco.get(giocatoreCorrenteIndex) instanceof BOT) {
                if(!finish) {
                    puoiToccare = false;
                    BOT bot = (BOT) listaGiocatoriCampoGioco.get(giocatoreCorrenteIndex);
                    GiocaBot(bot);
                }else System.out.println("BLOCCATO");
            } else {
                puoiToccare = true;
            }
            System.out.println("Passaggio al giocatore successivo");
        }else {
            System.out.println("PARTITA FINITA");
        }
    }

    public void GiocaBot(BOT bot) {
            Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(2), event -> {
                if(!finish) {
                    bot.pescaCarta(buttonPesca);
                }else System.out.println("BLOCCATO");
            }));
            timeline.play();
            Timeline timeline1 = new Timeline(new KeyFrame(Duration.seconds(3), event -> {
                if(!finish) {
                    nonGiocata=0;
                    cartaIngrandita = getManoGiocatoreCorrente()[0];
                    cartaIngrandita.setFitWidth(cartaIngrandita.getFitWidth() * 1.2);
                    cartaIngrandita.setFitHeight(cartaIngrandita.getFitHeight() * 1.2);
                    cardStates.put(cartaIngrandita, true);
                    bot.giocaCarta(buttonGiocare);

                    if(nonGiocata==1) {
                        resetOtherCards(cartaIngrandita);
                        cartaIngrandita = null;
                        cartaIngrandita = getManoGiocatoreCorrente()[1];
                        bot.giocaCarta(buttonGiocare);
                    }

                    if(nonGiocata==2) {
                        resetOtherCards(cartaIngrandita);
                        cartaIngrandita = null;
                        cartaIngrandita = getManoGiocatoreCorrente()[2];
                        bot.giocaCarta(buttonGiocare);
                    }
                    resetOtherCards(cartaIngrandita);
                    cartaIngrandita = null;

                    if(nonGiocata==3) {
                        Random random = new Random();
                        int i = random.nextInt(3);
                        cartaIngrandita = getManoGiocatoreCorrente()[i];
                        bot.scartaCarta(buttonScartare);
                    }
                }else System.out.println("BLOCCATO");
            }));
            timeline1.play();
    }


    // Metodo per ottenere la mano del giocatore corrente utilizzando l'indice del giocatore
    private ImageView[] getManoGiocatoreCorrente() {
        switch (giocatoreCorrenteIndex) {
            case 0:
                System.out.println("MANO: 0");
                return new ImageView[]{g1_riga1_pos1, g1_riga1_pos2, g1_riga1_pos3};

            case 1:
                System.out.println("MANO: 1");
                return new ImageView[]{g2_riga1_pos1, g2_riga1_pos2, g2_riga1_pos3};
            case 2:
                System.out.println("MANO: 2");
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
                campoGiocoGiocatoreCorrente = new ImageView[][]{
                        {g1_riga2_pos1, g1_riga2_pos2, g1_riga2_pos3},
                        {g1_riga3_pos1, g1_riga3_pos2},
                        {g1_riga4_pos1, g1_riga4_pos2, g1_riga4_pos3},
                        {g1_riga5_pos1, g1_riga5_pos2}
                };
                break;
            case 1:
                campoGiocoGiocatoreCorrente = new ImageView[][]{
                        {g2_riga2_pos1, g2_riga2_pos2, g2_riga2_pos3},
                        {g2_riga3_pos1, g2_riga3_pos2},
                        {g2_riga4_pos1, g2_riga4_pos2, g2_riga4_pos3},
                        {g2_riga5_pos1, g2_riga5_pos2}
                };
                break;
            case 2:
                campoGiocoGiocatoreCorrente = new ImageView[][]{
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

    // public ImageView isRigaCompleta(int giocatoreCorrenteIndex, int livelloCorrente) {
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
        }
    }


    private ImageView[][] getCampoGiocoCorrente(int giocatoreCorrenteIndex) {
        ImageView[][] campoGiocoGiocatoreCorrente = null;

        // Determina il campo di gioco del giocatore corrente in base all'indice del giocatore
        switch (giocatoreCorrenteIndex) {
            case 0:
                campoGiocoGiocatoreCorrente = new ImageView[][]{
                        {g1_riga2_pos1, g1_riga2_pos2, g1_riga2_pos3},
                        {g1_riga3_pos1, g1_riga3_pos2},
                        {g1_riga4_pos1, g1_riga4_pos2, g1_riga4_pos3},
                        {g1_riga5_pos1, g1_riga5_pos2}
                };
                break;
            case 1:
                campoGiocoGiocatoreCorrente = new ImageView[][]{
                        {g2_riga2_pos1, g2_riga2_pos2, g2_riga2_pos3},
                        {g2_riga3_pos1, g2_riga3_pos2},
                        {g2_riga4_pos1, g2_riga4_pos2, g2_riga4_pos3},
                        {g2_riga5_pos1, g2_riga5_pos2}
                };
                break;
            case 2:
                campoGiocoGiocatoreCorrente = new ImageView[][]{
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

    public void partitaFinita() {
        buttonPesca.setVisible(false); // Nascondi il pulsante "Pesca"
        buttonScartare.setVisible(false); // Nascondi il pulsante "Scartare"
        buttonGiocare.setVisible(false); // Nascondi il pulsante "Giocare"

        Timeline vediCampoFinito = new Timeline(new KeyFrame(Duration.seconds(1.5), event -> {
            if (codicePartita.getText().startsWith("PC")) { //controllo che non sia una partita di un torneo
                try {

                    // Carica la vista del gioco da un file FXML
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("Partita_Finita.fxml"));
                    Parent root = loader.load();

                    // Configura la scena
                    Scene scene = new Scene(root);
                    Stage stage = new Stage();
                    stage.setScene(scene);

                    // Chiudi la finestra corrente (AccessoGiocatori)
                    Stage currentStage = (Stage) mazzoCarte.getScene().getWindow();
                    currentStage.close();

                    // Mostra la nuova finestra del gioco
                    stage.show();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                ModTorneoController.aggiornaSchermataTorneo(getGiocatoreVincente());
                try {
                    // Carica la vista del gioco da un file FXML
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("ModTorneo.fxml"));
                    Parent root = loader.load();

                    // Configura la scena
                    Scene scene = new Scene(root);
                    Stage stage = new Stage();
                    stage.setScene(scene);

                    // Chiudi la finestra corrente (AccessoGiocatori)
                    Stage currentStage = (Stage) mazzoCarte.getScene().getWindow();
                    currentStage.close();

                    // Mostra la nuova finestra del gioco
                    stage.show();
                } catch (Exception e) {
                    System.out.println("errore in partitafinita");
                    e.printStackTrace();
                }
            }

        }));
        vediCampoFinito.play();
    }

    private void gestisciVisibilitaCarte(int giocatoreCorrenteIndex) {
        // Inizializza la visibilità delle carte in base al giocatore corrente
        switch (giocatoreCorrenteIndex) {
            case 0:
                // Mostra le carte del giocatore 1 e nasconde quelle degli altri giocatori
                mostraCarteGiocatore(g1_riga1_pos1, g1_riga1_pos2, g1_riga1_pos3);

                nascondiCarteGiocatore(g2_riga1_pos1, g2_riga1_pos2, g2_riga1_pos3,
                        g3_riga1_pos1, g3_riga1_pos2, g3_riga1_pos3);
                break;
            case 1:
                // Mostra le carte del giocatore 2 e nasconde quelle degli altri giocatori
                mostraCarteGiocatore(g2_riga1_pos1, g2_riga1_pos2, g2_riga1_pos3);
                nascondiCarteGiocatore(g1_riga1_pos1, g1_riga1_pos2, g1_riga1_pos3,
                        g3_riga1_pos1, g3_riga1_pos2, g3_riga1_pos3);
                break;
            case 2:
                // Mostra le carte del giocatore 3 e nasconde quelle degli altri giocatori
                mostraCarteGiocatore(g3_riga1_pos1, g3_riga1_pos2, g3_riga1_pos3);
                nascondiCarteGiocatore(g1_riga1_pos1, g1_riga1_pos2, g1_riga1_pos3,
                        g2_riga1_pos1, g2_riga1_pos2, g2_riga1_pos3);
                break;
            default:
                System.err.println("Indice giocatore non valido.");
        }
    }

    // Metodo per mostrare le carte di un giocatore
    private void mostraCarteGiocatore(ImageView... carte) {
        Timeline mostraCarte = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
            for (ImageView carta : carte) {
                //if(carta!=null) {
                Image c = determinaImmagineCarta(carta);
                carta.setImage(c);
            }
        }));
        mostraCarte.play();
        //}
        // carta.setVisible(true);
    }

    // Metodo per nascondere le carte di un giocatore
    private void nascondiCarteGiocatore(ImageView... carte) {
        for (ImageView carta : carte) {
            if (determinaNomeCarta(carta) != "Nome non disponibile")
                carta.setImage(retroCarte.getImageView().getImage());
            //carta.setVisible(false);

        }
    }

    private Image determinaImmagineCarta(ImageView cartaImageView) {
        // Ottieni l'istanza di Carta associata all'ImageView
        Carta carta = carteAssociations.get(cartaImageView);
        if (carta != null) {
            // Se l'istanza di Carta è presente, ottieni il nome della carta
            return carta.getImageView().getImage();
        } else {
            // Gestisci il caso in cui non ci sia nessuna istanza di Carta associata
            return null;
        }
    }


    @FXML
    public void handleLeaderBoard(ActionEvent event) {
        try {
            // Carica il file FXML della nuova schermata
            FXMLLoader loader = new FXMLLoader(getClass().getResource("LeaderBoard.fxml"));
            Parent root = loader.load();
            // Configura la scena
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);

            // Chiudi la finestra corrente (pagina iniziale)
//            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
//            currentStage.close();
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    // Metodo per ottenere il nome dell'immagine da un ImageView
    public static String getPercorsoImmagine(ImageView imageView) {
        // Ottieni l'URL dell'immagine

        if (imageView.getImage() == null) {
            return "carta_assente";
        } else {
            String imageUrl = imageView.getImage().getUrl();
            // Ottieni l'ultima parte dell'URL, che dovrebbe essere il nome del file
            String[] url = imageUrl.split("/");
            return url[url.length - 1];
        }

    }


    //metodo per ottenre nome carta dall'URL dell'immagine
    private static String getNomeCarta(String URL) {
        switch (URL) {
            case Risorse.PERCORSO_IMMAGINE_ACQUA:
                return "ACQUA";
            case Risorse.PERCORSO_IMMAGINE_ACQUA_INVISIBILE:
                return "INVISIBILE";
            case Risorse.PERCORSO_IMMAGINE_PALA:
                return "PALA";
            case Risorse.PERCORSO_IMMAGINE_PALA_INVISIBILE:
                return "INVISIBILE";
            case Risorse.PERCORSO_IMMAGINE_SEME:
                return "SEME";
            case Risorse.PERCORSO_IMMAGINE_SEME_INVISIBILE:
                return "INVISIBILE";
            case Risorse.PERCORSO_IMMAGINE_LUCE:
                return "LUCE";
            case Risorse.PERCORSO_IMMAGINE_LUCE_INVISIBILE:
                return "INVISIBILE";
            case Risorse.PERCORSO_IMMAGINE_FERTILIZZANTE:
                return "FERTILIZZANTE";
            case Risorse.PERCORSO_IMMAGINE_FERTILIZZANTE_INVISIBILE:
                return "INVISIBILE";
            case Risorse.PERCORSO_IMMAGINE_CESOIE:
                return "CESOIE";
            case Risorse.PERCORSO_IMMAGINE_CESOIE_INVISIBILE:
                return "INVISIBILE";
            case Risorse.PERCORSO_IMMAGINE_CASSA:
                return "CASSA";
            case Risorse.PERCORSO_IMMAGINE_CASSA_INVISIBILE:
                return "INVISIBILE";
            case Risorse.PERCORSO_IMMAGINE_JOLLY:
                return "JOLLY";
            case Risorse.PERCORSO_IMMAGINE_MEGABOOST:
                return "MEGABOOST";
            case Risorse.PERCORSO_IMMAGINE_CAMBIACARTE:
                return "CAMBIACARTE";
            case "carta_assente":
                return "CARTA_ASSENTE";
            default:
                return null;
        }
    }

//    private ImageView restituisciPosizione(String nomeCarta, int giocatoreCorrente) {
//        ImageView[][] campoGiocoGiocatore = null;
//        switch (giocatoreCorrente) {
//            case 0:
//                campoGiocoGiocatore = new ImageView[][]{
//                        {g1_riga2_pos1, g1_riga2_pos2, g1_riga2_pos3},
//                        {g1_riga3_pos1, g1_riga3_pos2},
//                        {g1_riga4_pos1, g1_riga4_pos2, g1_riga4_pos3},
//                        {g1_riga5_pos1, g1_riga5_pos2}
//                };
//                break;
//            case 1:
//                campoGiocoGiocatore = new ImageView[][]{
//                        {g2_riga2_pos1, g2_riga2_pos2, g2_riga2_pos3},
//                        {g2_riga3_pos1, g2_riga3_pos2},
//                        {g2_riga4_pos1, g2_riga4_pos2, g2_riga4_pos3},
//                        {g2_riga5_pos1, g2_riga5_pos2}
//                };
//                break;
//            case 2:
//                campoGiocoGiocatore = new ImageView[][]{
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
//        int livelloAttuale = 0;
//        while (livelloAttuale < campoGiocoGiocatore.length) {
//            boolean rigaCompleta = isRigaCompleta(giocatoreCorrenteIndex, livelloAttuale);
//            System.out.println(rigaCompleta);
//            if (!rigaCompleta) {
//                // Se la riga del livello corrente non è completa, cerca la posizione libera in questo livello
//                for (int j = 0; j < campoGiocoGiocatore[livelloAttuale].length; j++) {
//                    ImageView carta = campoGiocoGiocatore[livelloAttuale][j];
//                    String nomeCartaInvisibile = determinaNomeCartaINVISIBILI(carta);
//                    if (nomeCarta.equals(nomeCartaInvisibile)) {
//                        return carta; // Restituisce l'ImageView della carta trovata
//                    } else if (nomeCarta.equals("JOLLY") && nomeCartaInvisibile != "Nome non disponibile") {
//                        return carta;
//                    } else if (nomeCarta.equals("MEGABOOST") && nomeCartaInvisibile != "Nome non disponibile") {
//                        ImageView[] rigaLivelloCorrente = getRigaLivelloCorrente(giocatoreCorrenteIndex, livelloAttuale);
//                        for (ImageView cartaDaSostituire : rigaLivelloCorrente) {
//                            Image image = new Image(Risorse.PERCORSO_IMMAGINE_MEGABOOST);
//                            cartaDaSostituire.setImage(image);
//                            // Rimuovi l'associazione della carta invisibile sostituita dalla mappa
//                            carteAssociationsInv.remove(cartaDaSostituire);
//
//                        }
//                        break;
//                    }
//                }
//            } else {
//                // Se la riga del livello corrente è completa, passa al livello successivo
//                livelloAttuale++;
//            }
//        }
//        return null; // Nessuna posizione libera trovata o nomeCarta è null
//    }


//        public void salvaPartita() {
//            String g1 = giocatore1.getText();
//            String g2 = giocatore2.getText();
//            String g3 = giocatore3.getText();
//            try {
//                // Apre il file in modalità sovrascrittura
//                PrintWriter writer = new PrintWriter(new FileWriter(codice_partita + ".txt", false));
//                // Scrive i nuovi dati nel file
//
//                writer.println(g1);
//                writer.println(g2);
//                writer.println(g3);
//
//                //GIOCATORE 1
//
//                writer.println(determinaNomeCarta(g1_riga1_pos1) + "," + determinaNomeCarta(g1_riga1_pos2) + "," + determinaNomeCarta(g1_riga1_pos3));
//                writer.println(getNomeCarta(getPercorsoImmagine(g1_riga2_pos1)) + "," + getNomeCarta(getPercorsoImmagine(g1_riga2_pos2)) + "," + getNomeCarta(getPercorsoImmagine(g1_riga2_pos3)));
//                writer.println(getNomeCarta(getPercorsoImmagine(g1_riga3_pos1)) + "," + getNomeCarta(getPercorsoImmagine(g1_riga3_pos2)));
//                writer.println(getNomeCarta(getPercorsoImmagine(g1_riga4_pos1)) + "," + getNomeCarta(getPercorsoImmagine(g1_riga4_pos2)) + "," + getNomeCarta(getPercorsoImmagine(g1_riga4_pos3)));
//                writer.println(getNomeCarta(getPercorsoImmagine(g1_riga5_pos1)) + "," + getNomeCarta(getPercorsoImmagine(g1_riga5_pos2)));
//
//                //GIOCATORE 2
//
//                writer.println(determinaNomeCarta(g2_riga1_pos1) + "," + determinaNomeCarta(g2_riga1_pos2) + "," + determinaNomeCarta(g2_riga1_pos3));
//                writer.println(getNomeCarta(getPercorsoImmagine(g2_riga2_pos1)) + "," + getNomeCarta(getPercorsoImmagine(g2_riga2_pos2)) + "," + getNomeCarta(getPercorsoImmagine(g2_riga2_pos3)));
//                writer.println(getNomeCarta(getPercorsoImmagine(g2_riga3_pos1)) + "," + getNomeCarta(getPercorsoImmagine(g2_riga3_pos2)));
//                writer.println(getNomeCarta(getPercorsoImmagine(g2_riga4_pos1)) + "," + getNomeCarta(getPercorsoImmagine(g2_riga4_pos2)) + "," + getNomeCarta(getPercorsoImmagine(g2_riga4_pos3)));
//                writer.println(getNomeCarta(getPercorsoImmagine(g2_riga5_pos1)) + "," + getNomeCarta(getPercorsoImmagine(g2_riga5_pos2)));
//
//                //GIOCATORE 3
//
//                writer.println(determinaNomeCarta(g3_riga1_pos1) + "," + determinaNomeCarta(g3_riga1_pos2) + "," + determinaNomeCarta(g3_riga1_pos3));
//                writer.println(getNomeCarta(getPercorsoImmagine(g3_riga2_pos1)) + "," + getNomeCarta(getPercorsoImmagine(g3_riga2_pos2)) + "," + getNomeCarta(getPercorsoImmagine(g3_riga2_pos3)));
//                writer.println(getNomeCarta(getPercorsoImmagine(g3_riga3_pos1)) + "," + getNomeCarta(getPercorsoImmagine(g3_riga3_pos2)));
//                writer.println(getNomeCarta(getPercorsoImmagine(g3_riga4_pos1)) + "," + getNomeCarta(getPercorsoImmagine(g3_riga4_pos2)) + "," + getNomeCarta(getPercorsoImmagine(g3_riga4_pos3)));
//                writer.println(getNomeCarta(getPercorsoImmagine(g3_riga5_pos1)) + "," + getNomeCarta(getPercorsoImmagine(g3_riga5_pos2)));
//
//                writer.println(mazzo.getCarteMazzo() + ",");
//
//                for (Carta element : carteScartate) {
//                    writer.print(element.getId() + ",");
//                }
//                // Chiude il writer
//                writer.close();
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//        }


    public void caricaCarteScartate(String fileName) {
        carteScartate.clear();
        try {
            BufferedReader lettura = new BufferedReader(new FileReader(fileName));
            String delims = ",";
            String riga = null;
            int lineNumber = 0;
            while ((riga = lettura.readLine()) != null && lineNumber < 44) {
                lineNumber++;
                if (lineNumber == 44) {
                    String[] elements = riga.split(",");
                    System.out.print("CARTE SCARTATE CARICATE: ");
                    for (String element : elements) {
                        carteScartate.push(new Carta(element.trim()));
                        System.out.print(element + " -- ");
                    }
                    System.out.println();
                    mazzo.setCarteScartate(carteScartate);
                }
            }
            lettura.close();
        } catch (IOException E) {
            E.printStackTrace();
        }
    }



    public void salvaPartita() {
        Label label;
        if (giocatoreCorrenteIndex == 0 && !haPescato) {
            if (!(listaGiocatoriCampoGioco.get(giocatoreCorrenteIndex) instanceof BOT)) {
                Stage confirmationStage = new Stage();
                confirmationStage.initModality(Modality.APPLICATION_MODAL);
                confirmationStage.setTitle("Conferma Salva ed Esci");


                if (!codicePartita.getText().startsWith("PT")) {
                    label = new Label("Vuoi davvero salvare e uscire dal gioco?");
                } else label = new Label("Vuoi davvero salvare la partita e tornare alla schermata del torneo?");
                Button btnAnnulla = new Button("Annulla");
                Button btnSi = new Button("Sì");

                btnAnnulla.setOnAction(event -> confirmationStage.close());
                btnSi.setOnAction(event -> {
                    saveAndExit();
                    confirmationStage.close();
                });

                HBox buttonBox = new HBox(10, btnAnnulla, btnSi);
                VBox vbox = new VBox(10, label, buttonBox);
                vbox.setSpacing(10);
                vbox.setStyle("-fx-padding: 10; -fx-alignment: center;");

                Scene scene = new Scene(vbox);
                confirmationStage.setScene(scene);
                confirmationStage.showAndWait();
            } else {
                finish=true;
                saveAndExit();
            }
        }
                else {
            mostraAlertErrore("SALVATAGGIO NON RIUSCITO", "per salvare la partita deve essere il turno del primo giocatore e non deve ancora aver pescato");
            System.out.println("per salvare la partita deve essere il turno del primo giocatore e non deve ancora aver pescato");
        }
    }

    private void mostraAlertErrore(String titolo, String messaggio) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titolo);
        alert.setHeaderText(null);
        alert.setContentText(messaggio);
        alert.showAndWait();
    }

    private void saveAndExit() {
        String g1 = giocatore1.getText();
        String g2 = giocatore2.getText();
        String g3 = giocatore3.getText();

        System.out.println(codicePartita.getText());
        try {
            // Apre il file in modalità sovrascrittura
            PrintWriter writer = new PrintWriter(new FileWriter(codicePartita.getText() + ".txt", false));
            // Scrive i nuovi dati nel file

            //LISTA GIOCATORI
            writer.println(g1);
            writer.println(g2);
            writer.println(g3);

            //MANO G1
            writer.println(determinaNomeCarta(g1_riga1_pos1));
            writer.println(determinaNomeCarta(g1_riga1_pos2));
            writer.println(determinaNomeCarta(g1_riga1_pos3));
            //MANO G2
            writer.println(determinaNomeCarta(g2_riga1_pos1));
            writer.println(determinaNomeCarta(g2_riga1_pos2));


            writer.println(determinaNomeCarta(g2_riga1_pos3));
            //MANO G3
            writer.println(determinaNomeCarta(g3_riga1_pos1));
            writer.println(determinaNomeCarta(g3_riga1_pos2));
            writer.println(determinaNomeCarta(g3_riga1_pos3));

            //CAMPO GIOCATORE 1
            writer.println(getNomeCarta(getPercorsoImmagine(g1_riga2_pos1)));
            writer.println(getNomeCarta(getPercorsoImmagine(g1_riga2_pos2)));
            writer.println(getNomeCarta(getPercorsoImmagine(g1_riga2_pos3)));

            writer.println(getNomeCarta(getPercorsoImmagine(g1_riga3_pos1)));
            writer.println(getNomeCarta(getPercorsoImmagine(g1_riga3_pos2)));

            writer.println(getNomeCarta(getPercorsoImmagine(g1_riga4_pos1)));
            writer.println(getNomeCarta(getPercorsoImmagine(g1_riga4_pos2)));
            writer.println(getNomeCarta(getPercorsoImmagine(g1_riga4_pos3)));

            writer.println(getNomeCarta(getPercorsoImmagine(g1_riga5_pos1)));
            writer.println(getNomeCarta(getPercorsoImmagine(g1_riga5_pos2)));

            //CAMPO GIOCATORE 2
            writer.println(getNomeCarta(getPercorsoImmagine(g2_riga2_pos1)));
            writer.println(getNomeCarta(getPercorsoImmagine(g2_riga2_pos2)));
            writer.println(getNomeCarta(getPercorsoImmagine(g2_riga2_pos3)));

            writer.println(getNomeCarta(getPercorsoImmagine(g2_riga3_pos1)));
            writer.println(getNomeCarta(getPercorsoImmagine(g2_riga3_pos2)));

            writer.println(getNomeCarta(getPercorsoImmagine(g2_riga4_pos1)));
            writer.println(getNomeCarta(getPercorsoImmagine(g2_riga4_pos2)));
            writer.println(getNomeCarta(getPercorsoImmagine(g2_riga4_pos3)));

            writer.println(getNomeCarta(getPercorsoImmagine(g2_riga5_pos1)));
            writer.println(getNomeCarta(getPercorsoImmagine(g2_riga5_pos2)));

            //CAMPO GIOCATORE 3
            writer.println(getNomeCarta(getPercorsoImmagine(g3_riga2_pos1)));
            writer.println(getNomeCarta(getPercorsoImmagine(g3_riga2_pos2)));
            writer.println(getNomeCarta(getPercorsoImmagine(g3_riga2_pos3)));

            writer.println(getNomeCarta(getPercorsoImmagine(g3_riga3_pos1)));
            writer.println(getNomeCarta(getPercorsoImmagine(g3_riga3_pos2)));

            writer.println(getNomeCarta(getPercorsoImmagine(g3_riga4_pos1)));
            writer.println(getNomeCarta(getPercorsoImmagine(g3_riga4_pos2)));
            writer.println(getNomeCarta(getPercorsoImmagine(g3_riga4_pos3)));

            writer.println(getNomeCarta(getPercorsoImmagine(g3_riga5_pos1)));
            writer.println(getNomeCarta(getPercorsoImmagine(g3_riga5_pos2)));

            for (String element : mazzo.getCarteMazzo()) {
                writer.print(element + ",");
            }

            writer.println();

            for (Carta element : carteScartate) {
                writer.print(element.getId() + ",");
            }
            // Chiude il writer


//                writer.flush();
            writer.close();

            System.out.println("SALVATAGGIO ESEGUITO CON SUCCESSO");
        } catch (IOException e) {
            e.printStackTrace();
        }
        //} else {
        //    System.out.println("per salvare la partita deve essere il turno del primo giocatore e non deve ancora aver pescato");
        //}

        // Implementa la logica di salvataggio del gioco qui
        System.out.println("Partita salvata!");
        if (codicePartita.getText().startsWith("PT")) {
            modificaPrimaRigaTorneoSalvato(ModTorneoController.getCodiceTorneo()+".txt");
            // Recupera la finestra attuale
            Stage stageAttuale = (Stage) buttonPesca.getScene().getWindow();
            try {
                // Carica la schermata precedente
                FXMLLoader loader = new FXMLLoader(getClass().getResource("ModTorneo.fxml"));
                Parent root = loader.load();

                // Crea una nuova scena
                Scene scene = new Scene(root);

                // Ottieni la finestra della schermata precedente dal loader
                Stage stagePrecedente = new Stage();
                stagePrecedente.setScene(scene);

                // Chiudi la finestra attuale
                stageAttuale.close();

                // Mostra la finestra della schermata precedente
                stagePrecedente.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            System.exit(0);
        } // Chiude l'applicazione
    }

        private void modificaPrimaRigaTorneoSalvato(String filePath){
        System.out.println(filePath);
            String newFirstLine = "TORNEO SALVATO";

            try {
                List<String> lines = Files.readAllLines(Paths.get(filePath));

                // Modifica la prima riga
                if (!lines.isEmpty()) {
                    lines.set(0, newFirstLine);
                }

                // Scrivi nuovamente tutte le righe nel file
                Files.write(Paths.get(filePath), lines, StandardOpenOption.TRUNCATE_EXISTING); //StandardOpenOption.TRUNCATE_EXISTING serve a cancellare tutto il vecchio contenuto del file così da essere sicuri che ci sarà solo il nuovo

                System.out.println("La prima riga è stata aggiornata con successo.");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

}