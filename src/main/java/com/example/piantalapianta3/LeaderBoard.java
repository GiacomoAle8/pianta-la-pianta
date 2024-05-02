package com.example.piantalapianta3;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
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
import javafx.scene.control.TextArea;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LeaderBoard implements Initializable {
    @FXML
    private TableView<Giocatore> TableView;
    @FXML
    private TableColumn<Giocatore, String> username;
    @FXML
    private TableColumn<Giocatore, Integer> partiteVinte;
    @FXML
    private TableColumn<Giocatore, Integer> partiteGiocate;


    private ObservableList<Giocatore> giocatori;
    private Stage stage;
    private Scene scene;
    private Parent root;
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
            GIOCATORI.add(new Giocatore(str[0], Integer.parseInt(str[1]), Integer.parseInt(str[2])));
        }
        FXCollections FXCollections = null;
        ObservableList<Giocatore> listaGiocatori = FXCollections.observableArrayList(GIOCATORI);
        username.setCellValueFactory(new PropertyValueFactory<Giocatore, String>("Username"));
        partiteVinte.setCellValueFactory(new PropertyValueFactory<Giocatore, Integer>("PartiteVinte"));
        partiteGiocate.setCellValueFactory(new PropertyValueFactory<Giocatore, Integer>("PartiteGiocate"));
        TableView.setItems(listaGiocatori);

    }


    // Metodo per visualizzare il contenuto del file


    // Metodo per visualizzare il contenuto della TableView in un Alert
  @FXML  public void visualizzaContenutoTableView() {
        ObservableList<TableColumn<Giocatore, ?>> colonne = TableView.getColumns();
        StringBuilder contenuto = new StringBuilder();

        // Recupera il nome delle colonne
        for (TableColumn<Giocatore, ?> colonna : colonne) {
            contenuto.append(colonna.getText()).append("\t");
        }
        contenuto.append("\n");

        // Recupera i dati della TableView
        ObservableList<Giocatore> righe = TableView.getItems();
        for (Giocatore giocatore : righe) {
            contenuto.append(giocatore.getUsername()).append("\t")
                    .append(giocatore.getPartiteVinte()).append("\t")
                    .append(giocatore.getPartiteGiocate()).append("\n");
        }

        // Mostra il contenuto in un Alert
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Contenuto della LeaderBoard");
        alert.setHeaderText(null);
        alert.setContentText(contenuto.toString());
        alert.showAndWait();

    }
}





