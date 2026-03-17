package com.example.proyectouno;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                MainApp.class.getResource("/com/example/proyectouno/view/main.fxml")
        );
        Scene scene = new Scene(fxmlLoader.load(), 800, 600);
        scene.getStylesheets().add(
                MainApp.class.getResource("/com/example/proyectouno/css/styles.css").toExternalForm()
        );
        stage.setTitle("Simulador de Pérdida de Peso");
        stage.setMinWidth(700);
        stage.setMinHeight(500);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}