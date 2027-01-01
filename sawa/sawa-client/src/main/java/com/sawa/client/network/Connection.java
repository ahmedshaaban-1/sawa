package com.sawa.client.network;

import com.sawa.rmi.ChatService;
import javafx.application.Platform;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

public class Connection {
    private static final String HOST = "127.0.0.1";
    private static final int PORT = 1099;

    private final ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor();
    private volatile ChatService service;
    private final Consumer<Boolean> onChange;

    public Connection(Consumer<Boolean> onChange) {
        this.onChange = onChange;
    }

    public void start() {
        executor.scheduleWithFixedDelay(this::check, 0, 3, TimeUnit.SECONDS);
    }

    private void check() {
        try {
            if (service == null) {
                Registry registry = LocateRegistry.getRegistry(HOST, PORT);
                service = (ChatService) registry.lookup(ChatService.SERVICE_NAME);
            }
            service.ping();
            Platform.runLater(() -> onChange.accept(true));
        } catch (Exception e) {
            service = null;
            Platform.runLater(() -> onChange.accept(false));
            System.out.println(e.getMessage());
        }
    }

    public ChatService get() throws RemoteException {
        ChatService current = service;
        if (current == null) {
            throw new RemoteException("No connection to the server");
        }

        return current;
    }

    public void stop() {
        executor.shutdownNow();
    }
}
