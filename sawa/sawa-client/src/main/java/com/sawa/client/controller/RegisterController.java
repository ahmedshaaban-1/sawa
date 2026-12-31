package com.sawa.client.controller;

import javafx.fxml.FXML;

public class RegisterController extends BaseController {
    @FXML
    public void onCreate() {
        System.out.println("Register Controller");
    }

    @FXML
    public void onBack() {
        navigator.showLogin();
    }
}
