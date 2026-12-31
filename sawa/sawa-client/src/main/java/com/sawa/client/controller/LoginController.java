package com.sawa.client.controller;

import javafx.fxml.FXML;

public class LoginController extends BaseController {
    @FXML
    public void onLogin() {
        System.out.println("LoginController");
    }

    @FXML
    public void onRegister() {
        navigator.showRegister();
    }
}
