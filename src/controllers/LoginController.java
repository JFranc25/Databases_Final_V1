package controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import service.AuthService;
import service.Session;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.sql.ResultSet;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;

    public void handleLogin() {
        try {
            ResultSet rs = AuthService.login(
                    usernameField.getText(),
                    passwordField.getText()
            );

            if (rs != null && rs.next()) {

                Session.userId = rs.getInt("user_id");
                Session.username = rs.getString("username");
                Session.role = rs.getString("role");

                if (Session.role.equals("customer")) {
                    loadScene("MainView.fxml");
                } else if (Session.role.equals("employee")) {
                    loadScene("EmployeeView.fxml");
                } else if (Session.role.equals("admin")) {
                    loadScene("AdminView.fxml");
                }

            } else {
                showAlert("Invalid username or password.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadScene(String file) throws Exception {
        Stage stage = (Stage) usernameField.getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/" + file));
        Scene scene = new Scene(loader.load());
        stage.setScene(scene);
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(msg);
        alert.show();
    }
    @FXML
    public void goToRegister() {
        try {
            Stage stage = (Stage) usernameField.getScene().getWindow();
            Parent root = FXMLLoader.load(getClass().getResource("/RegisterView.fxml"));
            stage.setScene(new Scene(root));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}