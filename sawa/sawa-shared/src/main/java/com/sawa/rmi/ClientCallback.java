package com.sawa.rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.time.Instant;

import com.sawa.dto.MessageDto;
import com.sawa.model.CallStatus;

public interface ClientCallback extends Remote {
  void onMessageReceived(MessageDto message) throws RemoteException;

  void onMessageDelivered(String conversationId, String messageId, String userId, Instant deliveredAt)
      throws RemoteException;

  void onMessageRead(String conversationId, String lastReadMessageId, String userId, Instant readAt)
      throws RemoteException;

  void onCallStatusChanged(String callId, String conversationId, CallStatus status) throws RemoteException;
}
