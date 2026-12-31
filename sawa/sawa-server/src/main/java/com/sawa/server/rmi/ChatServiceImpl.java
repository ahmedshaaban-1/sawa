package com.sawa.server.rmi;

import com.sawa.dto.ConversationDto;
import com.sawa.dto.LoginResultDto;
import com.sawa.dto.MessageDto;
import com.sawa.exception.ChatException;
import com.sawa.model.MessageType;
import com.sawa.rmi.ChatService;
import com.sawa.rmi.ClientCallback;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;

public class ChatServiceImpl extends UnicastRemoteObject implements ChatService {
    public ChatServiceImpl(int port) throws RemoteException {
        super(port);
    }

    @Override
    public LoginResultDto login(String s, String s1, ClientCallback clientCallback) throws RemoteException, ChatException {
        return null;
    }

    @Override
    public void logout(String s) throws RemoteException, ChatException {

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
}
