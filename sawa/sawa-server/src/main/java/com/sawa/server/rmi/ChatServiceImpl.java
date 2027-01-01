package com.sawa.server.rmi;

import com.sawa.dto.ConversationDto;
import com.sawa.dto.LoginResultDto;
import com.sawa.dto.MessageDto;
import com.sawa.exception.ChatException;
import com.sawa.model.MessageType;
import com.sawa.rmi.ChatService;
import com.sawa.rmi.ClientCallback;
import com.sawa.server.service.AuthService;
import com.sawa.server.utils.Task;

import java.io.Serial;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.SQLException;
import java.util.List;

public class ChatServiceImpl extends UnicastRemoteObject implements ChatService {
    @Serial
    private static final long serialVersionUID = 1L;

    private final transient AuthService authService;

    public ChatServiceImpl(AuthService authService) throws RemoteException {
        super(0);
        this.authService = authService;
    }

    @Override
    public void register(String displayedName, String username, String phone, String password) throws RemoteException, ChatException {
        handle(() -> {
            authService.register(displayedName, username, phone, password);
            return null;
        });
    }

    @Override
    public LoginResultDto login(String usernameOrPhone, String password, ClientCallback clientCallback) throws ChatException {
        return handle(() -> authService.login(usernameOrPhone, password, clientCallback));
    }

    @Override
    public void ping() throws RemoteException {

    }

    @Override
    public void logout(String token) throws RemoteException, ChatException {
        authService.logout(token);
    }

    @Override
    public List<ConversationDto> getConversations(String s) throws RemoteException, ChatException {
        return List.of();
    }

    @Override
    public List<MessageDto> getMessages(String s, String s1, int i, String s2) throws RemoteException, ChatException {
        return List.of();
    }

    @Override
    public MessageDto sendMessage(String s, String s1, MessageType messageType, String s2, String s3, List<String> list) throws RemoteException, ChatException {
        return null;
    }

    private <T> T handle(Task<T> task) throws ChatException {
        try {
            return task.run();
        } catch (SQLException | RuntimeException e) {
            throw new ChatException("SERVER_ERROR", "Something went wrong, please try again");
        }
    }
}
