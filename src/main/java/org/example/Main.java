package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import java.awt.*;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        Label label = new Label("Hola gente"); //Nuevo mensaje
        Button boton = new Button("Cambiar mensaje"); //Nuevo botón
        boton.setOnAction(e -> label.setText("Adios gente")); //Cambiar el mensaje al hacer clic en el botón

        VBox vbox = new VBox(10); //Crear caja para meter los objetos --> tamaño pixel
        vbox.getChildren().addAll(label, boton); //Meter los objetos
        Scene scene = new Scene(vbox,200,200); //Nueva ventana
        primaryStage.setTitle("Cambiar texto al clicar el botón");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
