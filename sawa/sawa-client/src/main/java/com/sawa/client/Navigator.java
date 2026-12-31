package com.sawa.client;

import com.sawa.client.controller.BaseController;
import com.sawa.rmi.ChatService;
import javafx.concurrent.Task;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URL;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Navigator {
    private final Scene scene;
    private ChatService chatService;
    private boolean connecting;

    public Navigator(Scene scene) {
        this.scene = scene;
    }

    public void load() {
        if (connecting) {
            return;
        }

        connecting = true;

        showConnecting();

        Task<ChatService> task = new Task<>() {
            @Override
            protected ChatService call() throws Exception {
                Registry registry = LocateRegistry.getRegistry("127.0.0.1", 1099);
                return (ChatService) registry.lookup(ChatService.SERVICE_NAME);
            }
        };

        task.setOnSucceeded(even -> {
            connecting = false;
            chatService = task.getValue();
            showLogin();
            System.out.println("Chat service is ready");
        });

        task.setOnFailed(even -> {
            connecting = false;
            chatService = null;
            show(View.SERVER_ERROR);
        });

        Thread thread = new Thread(task, "rmi-connection-thread");
        thread.setDaemon(true);
        thread.start();
    }

    public void showConnecting() {
        show(View.CONNECTING);
    }

    public void showLogin() {
        show(View.LOGIN);
    }

    public void showRegister() {
        show(View.REGISTER);
    }

    public void show(View view) {
        try {
            URL resource = getClass().getResource("view/" + view.getValue() + ".fxml");

            if (resource == null) {
                throw new IllegalArgumentException("View not found: " + view.getValue());
            }

            FXMLLoader loader = new FXMLLoader(resource);
            Parent root = loader.load();
            BaseController controller = loader.getController();

            if (controller == null) {
                throw new IllegalStateException("FXML has no controller: " + view);
            }

            controller.init(this, chatService);
            scene.setRoot(root);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
