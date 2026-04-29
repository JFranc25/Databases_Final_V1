package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import service.AuthService;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
public class RegisterController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private TextField nameField;
    @FXML private TextField contactField;

    public void handleRegister() {
        try {
            AuthService.register(
                    usernameField.getText(),
                    passwordField.getText(),
                    nameField.getText(),
                    contactField.getText()
            );

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Account created successfully.");
            alert.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}