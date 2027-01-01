package com.sawa.server.session;

import com.sawa.dto.MessageDto;
import com.sawa.rmi.ClientCallback;

import java.rmi.RemoteException;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class OnlineUsers {
    private final Map<UUID, ClientCallback> onlineUsers = new ConcurrentHashMap<>();
    private final Executor executor = Executors.newVirtualThreadPerTaskExecutor();

    public void add(UUID userId, ClientCallback callback) {
        if (callback != null) {
            onlineUsers.put(userId, callback);
        }
    }

    public void remove(UUID userId) {
        onlineUsers.remove(userId);
    }

    public void push(UUID userId, MessageDto message) {
        ClientCallback callback = onlineUsers.get(userId);

        executor.execute(() -> {
            if (callback != null) {
                try {
                    callback.onMessageReceived(message);
                } catch (RemoteException e) {
                    onlineUsers.remove(userId);
                }
            }
        });
    }
}
