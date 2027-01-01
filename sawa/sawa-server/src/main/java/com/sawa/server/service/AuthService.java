package com.sawa.server.service;

import com.sawa.dto.LoginResultDto;
import com.sawa.exception.ChatException;
import com.sawa.rmi.ClientCallback;
import com.sawa.server.dao.UserDao;
import com.sawa.server.session.OnlineUsers;
import com.sawa.server.session.SessionManager;
import com.sawa.server.utils.Password;

import java.sql.SQLException;
import java.util.Optional;
import java.util.UUID;

public class AuthService {
    private final UserDao users;
    private final OnlineUsers onlineUsers;
    private final SessionManager sessionManager;

    public AuthService(UserDao users, OnlineUsers onlineUsers, SessionManager sessionManager) {
        this.users = users;
        this.onlineUsers = onlineUsers;
        this.sessionManager = sessionManager;
    }

    public void register(String displayedName, String username, String phone, String password) throws ChatException {
        if (displayedName == null || displayedName.isBlank() || displayedName.length() > 60 ||
                username == null || !username.matches("\\w{3,30}") ||
                phone == null || !phone.matches("\\+?\\d{8,15}")) {
            throw new ChatException("INVALID_INPUT", "Check your input");
        }

        if(!Password.checkPassword(password)){
            throw new ChatException("INVALID_PASSWORD", "Weak Password");
        }

        try {
            users.create(displayedName.strip(), username, phone, Password.hashPassword(password));
        } catch (SQLException e) {
            throw new ChatException("USER_EXISTS", e.getMessage());
        }
    }

    public LoginResultDto login(String usernameOrPhone, String password, ClientCallback clientCallback) throws SQLException, ChatException {
        Optional<UserDao.Credentials> found = users.find(usernameOrPhone);

        if (found.isEmpty() || password.isEmpty() || !Password.verifyPassword(password, found.get().password_hash())) {
            throw new ChatException("BAD_LOGIN", "Incorrect username or password");
        }

        UUID userId = UUID.fromString(found.get().user().userId());
        onlineUsers.add(userId, clientCallback);
        return new LoginResultDto(sessionManager.create(userId), found.get().user());
    }

    public void logout(String token) throws ChatException {
        onlineUsers.remove(sessionManager.get(token));
        sessionManager.remove(token);
    }
}
