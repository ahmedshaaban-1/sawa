package com.sawa.client.controller;

import com.sawa.client.Navigator;
import com.sawa.rmi.ChatService;

public abstract class BaseController {
    protected Navigator navigator;
    protected ChatService chatService;

    public void init(Navigator navigator, ChatService chatService) {
        this.navigator = navigator;
        this.chatService = chatService;
    }
}
