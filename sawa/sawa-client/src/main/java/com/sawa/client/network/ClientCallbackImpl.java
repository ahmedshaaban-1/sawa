package com.sawa.client.network;

import com.sawa.dto.MessageDto;
import com.sawa.model.CallStatus;
import com.sawa.rmi.ClientCallback;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.time.Instant;

public class ClientCallbackImpl extends UnicastRemoteObject implements ClientCallback {
    public ClientCallbackImpl() throws RemoteException {
        super(0);
    }

    @Override
    public void onMessageReceived(MessageDto messageDto) throws RemoteException {

    }

    @Override
    public void onMessageDelivered(String s, String s1, String s2, Instant instant) throws RemoteException {

    }

    @Override
    public void onMessageRead(String s, String s1, String s2, Instant instant) throws RemoteException {

    }

    @Override
    public void onCallStatusChanged(String s, String s1, CallStatus callStatus) throws RemoteException {

    }
}
