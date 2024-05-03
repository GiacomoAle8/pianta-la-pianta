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
import javafx.fxml.FXMLLoader;

import java.io.IOException;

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
    private TableColumn<Giocatore, Integer> columnT_Giocati;
    @FXML
    private TableColumn<Giocatore, Integer> columnT_Vinti;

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
        columnT_Giocati.setCellValueFactory(new PropertyValueFactory<>("torneiGiocati"));
        columnT_Vinti.setCellValueFactory(new PropertyValueFactory<>("torneiVinti"));
        TableView.setItems(listaGiocatori);
    }


    // Metodo per visualizzare il contenuto del file
    // Metodo per visualizzare il contenuto della TableView in un Alert
    @FXML
    public void visualizzaContenutoTableView() {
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
                    .append(giocatore.getPartiteGiocate()).append("\n")
                    .append(giocatore.getTorneiGiocati()).append("\t")
                    .append(giocatore.getTorneiVinti()).append("\t");
        }

        // Mostra il contenuto in un Alert
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Contenuto della LeaderBoard");
        alert.setHeaderText(null);
        alert.setContentText(contenuto.toString());
        alert.showAndWait();
    }

    // Metodo per gestire il click sul pulsante per passare ad un'altra schermata
    @FXML
    public void handleLeaderBoard() {
        try {
            // Carica il file FXML della nuova schermata
            FXMLLoader loader = new FXMLLoader(getClass().getResource("LeaderBoard.fxml"));
            Parent root = loader.load();

            // Crea una nuova scena
            Scene scene = new Scene(root);

            // Ottieni il riferimento alla scena attuale
            Stage stage = (Stage) TableView.getScene().getWindow();

            // Imposta la nuova scena
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args){

    }
}
