package com.sawa.server.session;

import com.sawa.exception.ChatException;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class SessionManager {
    private final SecureRandom random = new SecureRandom();
    private final Map<String, UUID> sessions = new ConcurrentHashMap<>();

    public String create(UUID userId) {
        byte[] randomBytes = new byte[32];
        random.nextBytes(randomBytes);

        String token = Base64.getUrlEncoder().withoutPadding().encodeToString(randomBytes);
        sessions.put(token, userId);

        return token;
    }

    public void remove(String token) {
        sessions.remove(token);
    }

    public UUID get(String token) throws ChatException {
        UUID userId = token == null ? null : sessions.get(token);

        if (userId == null) {
            throw new ChatException("UNAUTHORIZED", "Please login again");
        }

        return userId;
    }
}
