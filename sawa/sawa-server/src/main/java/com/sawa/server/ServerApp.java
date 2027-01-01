package com.sawa.server;

import com.sawa.rmi.ChatService;
import com.sawa.server.dao.UserDao;
import com.sawa.server.db.Database;
import com.sawa.server.rmi.ChatServiceImpl;
import com.sawa.server.service.AuthService;
import com.sawa.server.session.OnlineUsers;
import com.sawa.server.session.SessionManager;

import javax.sql.DataSource;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServerApp {
    private static final int PORT = 1099;
    private static Registry registry;
    private static ChatServiceImpl service;

    static void main(String[] args) throws Exception {
        DataSource db = Database.getDataSource();
        UserDao users = new UserDao(db);
        OnlineUsers online = new OnlineUsers();
        SessionManager sessions = new SessionManager();
        AuthService auth = new AuthService(users, online, sessions);

        service = new ChatServiceImpl(auth);
        registry = LocateRegistry.createRegistry(PORT);
        registry.rebind(ChatService.SERVICE_NAME, service);

        System.out.println("Server is running on port: " + PORT);
    }
}