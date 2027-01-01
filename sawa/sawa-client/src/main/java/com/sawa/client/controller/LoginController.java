package com.sawa.client.controller;

import com.sawa.dto.LoginResultDto;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController extends BaseController {
    @FXML
    private TextField loginField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Label errorLabel;

    private boolean loginFlag;

    @FXML
    public void onLogin() {
        if (loginFlag) {
            return;
        }

        errorLabel.setText("");

        String usernameOrPhone = loginField.getText().trim();
        String password = passwordField.getText();

        if (usernameOrPhone.isBlank() || password.isBlank()) {
            errorLabel.setText("All fields are required");
            return;
        }

        loginFlag = true;

        Task<LoginResultDto> task = new Task<>() {
            @Override
            protected LoginResultDto call() throws Exception {
                return connection.get().login(usernameOrPhone, password, navigator.getCallback());
            }
        };

        task.setOnSucceeded(event -> {
            // LoginResultDto loginResultDto = task.getValue();
            loginFlag = false;
            navigator.showMain();
        });

        task.setOnFailed(event -> {
            loginFlag = false;
            errorLabel.setText(task.getException().getMessage());
        });

        executor.execute(task);
    }

    @FXML
    public void onRegister() {
        navigator.showRegister();
    }
}
