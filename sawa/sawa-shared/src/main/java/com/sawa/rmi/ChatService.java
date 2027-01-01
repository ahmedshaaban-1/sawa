package com.sawa.rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

import com.sawa.dto.ConversationDto;
import com.sawa.dto.LoginResultDto;
import com.sawa.dto.MessageDto;
import com.sawa.exception.ChatException;
import com.sawa.model.MessageType;

public interface ChatService extends Remote {
  String SERVICE_NAME = "ChatService";

  LoginResultDto login(String usernameOrPhone, String password, ClientCallback callback)
      throws RemoteException, ChatException;

  void logout(String token) throws RemoteException, ChatException;

  List<ConversationDto> getConversations(String token) throws RemoteException, ChatException;

  List<MessageDto> getMessages(String token, String conversationId, int limit, String beforeMessageId)
      throws RemoteException, ChatException;

  MessageDto sendMessage(String token, String conversationId, MessageType messageType, String body, String replyToId,
      List<String> attachmentIds) throws RemoteException, ChatException;
}
