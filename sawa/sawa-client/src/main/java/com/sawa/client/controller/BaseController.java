package com.sawa.client.controller;

import com.sawa.client.network.Connection;
import com.sawa.client.navigation.Navigator;

import java.util.concurrent.ExecutorService;

public abstract class BaseController {
    protected Navigator navigator;
    protected Connection connection;
    protected ExecutorService executor;

    public void init(Navigator navigator, Connection connection, ExecutorService executor) {
        this.navigator = navigator;
        this.connection = connection;
        this.executor = executor;
    }
}
