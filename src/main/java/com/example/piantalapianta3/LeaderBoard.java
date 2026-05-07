package com.example.piantalapianta3;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import java.io.File;
import java.io.FileNotFoundException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import java.util.Scanner;
import javafx.scene.control.Alert;
import javafx.scene.Parent;
import javafx.scene.Scene;

public class LeaderBoard implements Initializable {
    @FXML
    private TableView<Giocatore> TableView;
    @FXML
    private TableColumn<Giocatore, String> columnUsername;
    @FXML
    private TableColumn<Giocatore, Integer> columnP_Giocate;
    @FXML
    private TableColumn<Giocatore, Integer> columnP_Vinte;
    @FXML
    private TableColumn<Giocatore, Integer> columnT_Vinti;
    @FXML
    private TableColumn<Giocatore, Integer> columnV_Totali;
    private ArrayList<Giocatore> GIOCATORI = new ArrayList<Giocatore>();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Scanner scan = null;
        try {
            scan = new Scanner(new File("LeaderBoardFile.csv"));
        } catch (FileNotFoundException e) {
            System.out.print("File non trovato");
        }

        while (scan.hasNextLine()) {
            String riga = scan.nextLine();
            String[] str = riga.split(",");
            if (str.length >= 5) {
                GIOCATORI.add(new Giocatore(str[0], Integer.parseInt(str[1]), Integer.parseInt(str[2]), Integer.parseInt(str[3]), Integer.parseInt(str[4])));
            }
        }
        scan.close();

        ObservableList<Giocatore> listaGiocatori = FXCollections.observableArrayList(GIOCATORI);
        columnUsername.setCellValueFactory(new PropertyValueFactory<>("Username"));
        columnP_Vinte.setCellValueFactory(new PropertyValueFactory<>("PartiteVinte"));
        columnP_Giocate.setCellValueFactory(new PropertyValueFactory<>("PartiteGiocate"));
        // Nuove associazioni per le colonne aggiunte
        columnT_Vinti.setCellValueFactory(new PropertyValueFactory<>("torneiVinti"));
        columnV_Totali.setCellValueFactory(new PropertyValueFactory<>("vittorieTotali"));
        TableView.setItems(listaGiocatori);

        // Imposta l'ordinamento sulla colonna delle Vittorie Totali
        TableView.getSortOrder().add(columnV_Totali);
        columnV_Totali.setSortType(TableColumn.SortType.DESCENDING); // Ordine decrescente
        TableView.sort();
    }
}