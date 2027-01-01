package com.sawa.client;

import com.sawa.client.navigation.Navigator;
import com.sawa.client.network.Connection;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ClientApp extends Application {
    private Connection connection;
    private Navigator navigator;
    private final ExecutorService executor = Executors.newFixedThreadPool(10);

    @Override
    public void start(Stage stage) {
        Label bar = new Label("Connection lost. Reconnecting...");
        bar.setAlignment(Pos.CENTER);
        bar.setStyle("-fx-background-color: #e9a23b; -fx-padding: 6;");
        bar.setVisible(false);
        bar.setManaged(false);

        BorderPane root = new BorderPane();
        root.setTop(bar);

        Scene scene = new Scene(root, 800, 550);
        bar.prefWidthProperty().bind(scene.widthProperty());
        scene.getStylesheets().add(
                getClass().getResource("css/sawa.css").toExternalForm());
        stage.setScene(scene);
        stage.setTitle("Sawa");

        connection = new Connection((online) -> {
            bar.setVisible(!online);
            bar.setManaged(!online);
            navigator.onStatus(online);
        });

        navigator = new Navigator(root, connection, executor);
        navigator.load();
        connection.start();
        stage.show();

    }

    @Override
    public void stop() throws Exception {
        executor.shutdown();
        navigator.close();
        connection.stop();
        super.stop();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
