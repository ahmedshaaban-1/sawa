package com.sawa.client.navigation;


import com.sawa.client.controller.BaseController;
import com.sawa.client.network.ClientCallbackImpl;
import com.sawa.client.network.Connection;
import com.sawa.rmi.ClientCallback;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URL;
import java.rmi.NoSuchObjectException;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.concurrent.ExecutorService;

public class Navigator {
    private final BorderPane root;
    private final Connection connection;
    private final ExecutorService executor;
    private ClientCallback callback;
    private boolean started;
    private View current;

    public Navigator(BorderPane root, Connection connection, ExecutorService executor) {
        this.root = root;
        this.executor = executor;
        this.connection = connection;
    }

    public void load() {
        show(View.CONNECTING);
    }

    public void onStatus(boolean online) {
        if (started) {
            return;
        }

        if (online) {
            started = true;
            showLogin();
        } else if (current != View.SERVER_ERROR) {
            show(View.SERVER_ERROR);
        }
    }

    public void showLogin() {
        show(View.LOGIN);
    }

    public void showRegister() {
        show(View.REGISTER);
    }

    public void showMain() {
        show(View.MAIN);
    }

    public void show(View view) {
        try {
            URL resource = getClass().getResource("/com/sawa/client/view/" + view.getValue() + ".fxml");

            if (resource == null) {
                throw new IllegalArgumentException("View not found: " + view.getValue());
            }

            FXMLLoader loader = new FXMLLoader(resource);
            Parent screen = loader.load();
            BaseController controller = loader.getController();

            if (controller == null) {
                throw new IllegalStateException("FXML has no controller: " + view);
            }

            controller.init(this, connection, executor);
            root.setCenter(screen);
            current = view;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

    }

    public synchronized ClientCallback getCallback() throws RemoteException {
        if (callback == null) {
            callback = new ClientCallbackImpl();
        }

        return callback;
    }

    public synchronized void close() {
        if (callback != null) {
            try {
                UnicastRemoteObject.unexportObject(callback, true);
            } catch (NoSuchObjectException e) {
                // already removed
            }
            callback = null;
        }
    }
}
