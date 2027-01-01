package com.sawa.client.controller;

import javafx.fxml.FXML;

public class ServerErrorController extends BaseController {
    @FXML
    public void onRetry() {
        navigator.load();
    }
}
