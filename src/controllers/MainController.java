package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import models.Vehicle;
import models.Reservation;
import service.CarRentalService;
import service.Session;
import service.AuthService;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.sql.ResultSet;

public class MainController {

    // TABLES
    @FXML private TableView<Vehicle> vehicleTable;
    @FXML private TableView<Reservation> reservationTable;

    // VEHICLE COLUMNS
    @FXML private TableColumn<Vehicle, Integer> colId;
    @FXML private TableColumn<Vehicle, String> colMake;
    @FXML private TableColumn<Vehicle, String> colModel;
    @FXML private TableColumn<Vehicle, String> colType;
    @FXML private TableColumn<Vehicle, Double> colPrice;
    @FXML private TableColumn<Vehicle, String> colStatus;

    // RESERVATION COLUMNS
    @FXML private TableColumn<Reservation, Integer> colResId;
    @FXML private TableColumn<Reservation, Integer> colVehicleId;
    @FXML private TableColumn<Reservation, String> colStart;
    @FXML private TableColumn<Reservation, String> colEnd;
    @FXML private TableColumn<Reservation, String> colResStatus;

    // INPUT FIELDS
    @FXML private TextField vehicleIdField;
    @FXML private DatePicker startDate;
    @FXML private DatePicker endDate;
    @FXML private TextField cancelField;

    // PROFILE FIELDS
    @FXML private Label welcomeLabel;
    @FXML private TextField nameField;
    @FXML private TextField contactField;

    // HISTORY TABLE
    @FXML private TableView<Reservation> historyTable;
    @FXML private TableColumn<Reservation, Integer> colHistId;
    @FXML private TableColumn<Reservation, Integer> colHistVehicle;
    @FXML private TableColumn<Reservation, String> colHistStart;
    @FXML private TableColumn<Reservation, String> colHistEnd;

    @FXML
    public void initialize() {

        // Vehicle table bindings
        colId.setCellValueFactory(new PropertyValueFactory<>("vehicleId"));
        colMake.setCellValueFactory(new PropertyValueFactory<>("make"));
        colModel.setCellValueFactory(new PropertyValueFactory<>("model"));
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        // Reservation table bindings
        colResId.setCellValueFactory(new PropertyValueFactory<>("reservationId"));
        colVehicleId.setCellValueFactory(new PropertyValueFactory<>("vehicleId"));
        colStart.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        colEnd.setCellValueFactory(new PropertyValueFactory<>("endDate"));
        colResStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        // History table bindings
        colHistId.setCellValueFactory(new PropertyValueFactory<>("reservationId"));
        colHistVehicle.setCellValueFactory(new PropertyValueFactory<>("vehicleId"));
        colHistStart.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        colHistEnd.setCellValueFactory(new PropertyValueFactory<>("endDate"));

        // Load data
        loadVehicles();
        loadReservations();
        loadProfile();
        loadHistory();
    }

    public void loadVehicles() {
        vehicleTable.getItems().setAll(CarRentalService.getAvailableVehicles());
    }

    public void loadReservations() {
        reservationTable.getItems().setAll(
                CarRentalService.getReservations(Session.userId)
        );
    }

    public void handleReservation() {
        try {
            if (vehicleIdField.getText().isEmpty()) {
                showAlert("Enter a vehicle ID.");
                return;
            }

            if (startDate.getValue() == null || endDate.getValue() == null) {
                showAlert("Select start and end dates.");
                return;
            }

            if (endDate.getValue().isBefore(startDate.getValue())) {
                showAlert("End date cannot be before start date.");
                return;
            }

            int vehicleId = Integer.parseInt(vehicleIdField.getText());

            CarRentalService.makeReservation(
                    Session.userId,
                    vehicleId,
                    startDate.getValue(),
                    endDate.getValue()
            );

            showAlert("Reservation successful.");

            clearReservationFields();
            loadVehicles();
            loadReservations();

        } catch (NumberFormatException e) {
            showAlert("Vehicle ID must be a number.");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Something went wrong.");
        }
    }

    public void handleCancel() {
        try {
            if (cancelField.getText().isEmpty()) {
                showAlert("Enter a reservation ID.");
                return;
            }

            int reservationId = Integer.parseInt(cancelField.getText());

            CarRentalService.cancelReservation(reservationId);

            showAlert("Reservation cancelled.");

            cancelField.clear();
            loadReservations();
            loadVehicles();

        } catch (NumberFormatException e) {
            showAlert("Reservation ID must be a number.");
        } catch (Exception e) {
            showAlert("Something went wrong.");
        }
    }

    public void loadProfile() {
        try {
            ResultSet rs = AuthService.getUserInfo(Session.userId);

            if (rs != null && rs.next()) {
                welcomeLabel.setText("Welcome, " + rs.getString("username"));
                nameField.setText(rs.getString("full_name"));
                contactField.setText(rs.getString("contact_info"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void handleUpdateProfile() {
        AuthService.updateProfile(
                Session.userId,
                nameField.getText(),
                contactField.getText()
        );

        showAlert("Profile updated.");
    }

    public void loadHistory() {
        historyTable.getItems().setAll(
                CarRentalService.getRentalHistory(Session.userId)
        );
    }

    private void clearReservationFields() {
        vehicleIdField.clear();
        startDate.setValue(null);
        endDate.setValue(null);
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(message);
        alert.show();
    }
    @FXML
    public void handleLogout() {
        try {
            Stage stage = (Stage) vehicleTable.getScene().getWindow();
            Parent root = FXMLLoader.load(getClass().getResource("/LoginView.fxml"));
            stage.setScene(new Scene(root));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}