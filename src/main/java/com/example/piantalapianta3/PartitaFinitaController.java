package com.example.piantalapianta3;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class PartitaFinitaController implements Initializable {
    @FXML
    private Label vincitore;
    //private static int giocatoreVicenteIndex = 0;

    private static String vincitoreFinale = CampoGiocoController.getGiocatoreVincente();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        vincitore.setText(vincitoreFinale);
    }
}
