package com.sawa.client;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class ClientApp extends Application {
    @Override
    public void start(Stage stage) {
        Scene scene = new Scene(new StackPane(), 800, 550);
        stage.setScene(scene);
        stage.setTitle("Sawa");
        stage.setWidth(800);
        stage.setHeight(550);
        new Navigator(scene).load();
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
