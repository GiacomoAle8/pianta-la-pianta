package com.example.piantalapianta3;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class HelloApplication extends Application {
    private static Scene scene;
    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = stage; // Assegna il riferimento della primaryStage
        FXMLLoader loader = new FXMLLoader(getClass().getResource("SchermataLogin.fxml"));
        scene = new Scene(loader.load());
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

    // Metodo per cambiare alla nuova schermata
    public static void changeScene(String fxml) throws IOException {
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("SchermataLogin.fxml"));
        scene = new Scene(loader.load());
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
