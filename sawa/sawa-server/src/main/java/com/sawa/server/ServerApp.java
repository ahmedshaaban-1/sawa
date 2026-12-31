package com.sawa.server;

import com.sawa.rmi.ChatService;
import com.sawa.server.db.Database;
import com.sawa.server.rmi.ChatServiceImpl;

import javax.sql.DataSource;
import java.io.IOException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.sql.SQLException;

public class ServerApp {
    private static final int PORT = 1099;
    private static Registry registry;
    private static ChatServiceImpl service;

    static void main(String[] args) throws IOException, SQLException {
        DataSource db = Database.getDataSource();

        service = new ChatServiceImpl(1100);
        registry = LocateRegistry.createRegistry(PORT);
        registry.rebind(ChatService.SERVICE_NAME, service);

        System.out.println("Server is running on port: " + PORT);
    }
}
