package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import models.User;
import models.Vehicle;
import service.AuthService;
import service.CarRentalService;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AdminController {

    // USERS TABLE
    @FXML private TableView<User> userTable;
    @FXML private TableColumn<User, Integer> colUserId;
    @FXML private TableColumn<User, String> colUsername;
    @FXML private TableColumn<User, String> colRole;
    @FXML private TableColumn<User, String> colName;
    @FXML private TableColumn<User, String> colContact;

    // VEHICLES TABLE
    @FXML private TableView<Vehicle> vehicleTable;
    @FXML private TableColumn<Vehicle, Integer> colVehId;
    @FXML private TableColumn<Vehicle, String> colVehMake;
    @FXML private TableColumn<Vehicle, String> colVehModel;
    @FXML private TableColumn<Vehicle, String> colVehType;
    @FXML private TableColumn<Vehicle, Double> colVehPrice;
    @FXML private TableColumn<Vehicle, String> colVehStatus;

    // INPUT FIELDS
    @FXML private TextField updateUserId;
    @FXML private TextField updateName;
    @FXML private TextField updateContact;
    @FXML private TextField deleteUserId;
    @FXML private TextField deleteVehicleId;

    @FXML
    public void initialize() {

        // USER TABLE
        colUserId.setCellValueFactory(new PropertyValueFactory<>("userId"));
        colUsername.setCellValueFactory(new PropertyValueFactory<>("username"));
        colRole.setCellValueFactory(new PropertyValueFactory<>("role"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("contact"));

        // VEHICLE TABLE
        colVehId.setCellValueFactory(new PropertyValueFactory<>("vehicleId"));
        colVehMake.setCellValueFactory(new PropertyValueFactory<>("make"));
        colVehModel.setCellValueFactory(new PropertyValueFactory<>("model"));
        colVehType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colVehPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colVehStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadUsers();
        loadVehicles();
    }

    public void loadUsers() {
        userTable.getItems().setAll(AuthService.getAllUsers());
    }

    public void loadVehicles() {
        vehicleTable.getItems().setAll(CarRentalService.getAllVehicles());
    }

    public void handleUpdateUser() {
        try {
            int id = Integer.parseInt(updateUserId.getText());

            AuthService.updateUser(id, updateName.getText(), updateContact.getText());

            showAlert("User updated.");
            loadUsers();

        } catch (Exception e) {
            showAlert("Invalid input.");
        }
    }

    public void handleDeleteUser() {
        try {
            int id = Integer.parseInt(deleteUserId.getText());

            AuthService.deleteUser(id);

            showAlert("User deleted.");
            loadUsers();

        } catch (Exception e) {
            showAlert("Invalid ID.");
        }
    }

    public void handleDeleteVehicle() {
        try {
            int id = Integer.parseInt(deleteVehicleId.getText());

            CarRentalService.deleteVehicle(id);

            showAlert("Vehicle deleted.");
            loadVehicles();

        } catch (Exception e) {
            showAlert("Invalid ID.");
        }
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(msg);
        alert.show();
    }
    @FXML
    public void handleLogout() {
        try {
            Stage stage = (Stage) userTable.getScene().getWindow();
            Parent root = FXMLLoader.load(getClass().getResource("/LoginView.fxml"));
            stage.setScene(new Scene(root));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}