package com.sawa.client.controller;

import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;


public class RegisterController extends BaseController {
    @FXML
    private TextField nameField;
    @FXML
    private TextField usernameField;
    @FXML
    private TextField phoneField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private PasswordField confirmField;
    @FXML
    private Label errorLabel;

    private boolean registered;

    @FXML
    public void onCreate() {
        if (registered) {
            return;
        }

        errorLabel.setText("");

        String name = nameField.getText().trim();
        String username = usernameField.getText().trim();
        String phone = phoneField.getText().trim();
        String password = passwordField.getText();
        String confirm = confirmField.getText();

        if (name.isBlank() || username.isBlank() || phone.isBlank() || password.isBlank() || confirm.isBlank()) {
            errorLabel.setText("Fill in all fields");
            return;
        }

        if (password.length() < 8 || password.length() > 72) {
            errorLabel.setText("Password must be between 8 and 72 characters");
            return;
        }

        if (!password.equals(confirm)) {
            errorLabel.setText("Passwords don't match");
            return;
        }

        registered = true;

        Task<Boolean> task = new Task<>() {
            @Override
            protected Boolean call() throws Exception {
                connection.get().register(name, username, phone, password);
                return true;
            }
        };

        task.setOnSucceeded(event -> {
            registered = false;
            onBack();
        });

        task.setOnFailed(event -> {
            registered = false;
            errorLabel.setText(task.getException().getMessage());
        });

        executor.execute(task);
    }

    @FXML
    public void onBack() {
        navigator.showLogin();
    }
}
