package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // Creo los tres botones de la interfaz
        Button boton1 = new Button("Botón 1");
        Button boton2 = new Button("Botón 2");
        Button boton3 = new Button("Botón 3");

        // HBox coloca los dos primeros botones en horizontal
        HBox filaBotones = new HBox(15);
        filaBotones.getChildren().addAll(boton1, boton2);

        // VBox coloca la fila de botones arriba y el tercer botón debajo
        VBox root = new VBox(15);
        root.getChildren().addAll(filaBotones, boton3);

        // Aplico alineación y separación para que se vea más ordenado
        filaBotones.setStyle("-fx-alignment: center;");
        root.setStyle("-fx-alignment: center; -fx-padding: 20;");

        // Creo la escena principal
        Scene scene = new Scene(root, 400, 250);

        // Configuro la ventana
        stage.setTitle("Ejercicio 4 - JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}