package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import models.User;
import models.Vehicle;
import models.Reservation;

import service.CarRentalService;
import service.Session;

public class EmployeeController {

    // VEHICLE TABLE
    @FXML private TableView<Vehicle> vehicleTable;
    @FXML private TableColumn<Vehicle, Integer> colId;
    @FXML private TableColumn<Vehicle, String> colMake;
    @FXML private TableColumn<Vehicle, String> colModel;
    @FXML private TableColumn<Vehicle, String> colType;
    @FXML private TableColumn<Vehicle, Double> colPrice;
    @FXML private TableColumn<Vehicle, String> colStatus;

    // INPUT FIELDS
    @FXML private TextField typeField;
    @FXML private TextField makeField;
    @FXML private TextField modelField;
    @FXML private TextField priceField;
    @FXML private TextField notesField;
    @FXML private TextField updateIdField;
    @FXML private TextField updatePriceField;
    @FXML private TextField maintenanceField;

    // CUSTOMER TABLE
    @FXML private TableView<User> customerTable;
    @FXML private TableColumn<User, Integer> colCustId;
    @FXML private TableColumn<User, String> colCustName;
    @FXML private TableColumn<User, String> colCustContact;

    // CUSTOMER RESERVATIONS
    @FXML private TableView<Reservation> customerReservationTable;
    @FXML private TableColumn<Reservation, Integer> colCustResId;
    @FXML private TableColumn<Reservation, Integer> colCustVehicle;
    @FXML private TableColumn<Reservation, String> colCustStart;
    @FXML private TableColumn<Reservation, String> colCustEnd;
    @FXML private TableColumn<Reservation, String> colCustStatus;

    @FXML
    public void initialize() {

        // VEHICLE TABLE
        colId.setCellValueFactory(new PropertyValueFactory<>("vehicleId"));
        colMake.setCellValueFactory(new PropertyValueFactory<>("make"));
        colModel.setCellValueFactory(new PropertyValueFactory<>("model"));
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        // CUSTOMER TABLE
        colCustId.setCellValueFactory(new PropertyValueFactory<>("userId"));
        colCustName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colCustContact.setCellValueFactory(new PropertyValueFactory<>("contact"));

        // RESERVATIONS TABLE
        colCustResId.setCellValueFactory(new PropertyValueFactory<>("reservationId"));
        colCustVehicle.setCellValueFactory(new PropertyValueFactory<>("vehicleId"));
        colCustStart.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        colCustEnd.setCellValueFactory(new PropertyValueFactory<>("endDate"));
        colCustStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        // CUSTOMER CLICK → LOAD RESERVATIONS
        customerTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, selectedUser) -> {
            if (selectedUser != null) {
                customerReservationTable.getItems().setAll(
                        CarRentalService.getCustomerReservations(selectedUser.getUserId())
                );
            }
        });

        loadVehicles();
        loadCustomers();
    }

    public void loadVehicles() {
        vehicleTable.getItems().setAll(CarRentalService.getAllVehicles());
    }

    public void loadCustomers() {
        customerTable.getItems().setAll(CarRentalService.getAllCustomers());
    }

    public void handleAddVehicle() {
        try {
            double price = Double.parseDouble(priceField.getText());

            CarRentalService.addVehicle(
                    typeField.getText(),
                    makeField.getText(),
                    modelField.getText(),
                    price
            );

            showAlert("Vehicle added.");
            clearVehicleFields();
            loadVehicles();

        } catch (Exception e) {
            showAlert("Invalid input.");
        }
    }

    public void handleUpdatePrice() {
        try {
            int id = Integer.parseInt(updateIdField.getText());
            double price = Double.parseDouble(updatePriceField.getText());

            CarRentalService.updateVehiclePrice(id, price);

            showAlert("Price updated.");
            updateIdField.clear();
            updatePriceField.clear();
            loadVehicles();

        } catch (Exception e) {
            showAlert("Invalid input.");
        }
    }

    public void handleMaintenance() {
        try {
            if (maintenanceField.getText().isEmpty()) {
                showAlert("Enter a vehicle ID.");
                return;
            }

            int id = Integer.parseInt(maintenanceField.getText());

            System.out.println("Employee ID: " + Session.userId);
            System.out.println("Vehicle ID: " + id);

            CarRentalService.setMaintenance(
                    id,
                    Session.userId,
                    notesField.getText()
            );

            showAlert("Maintenance recorded.");
            maintenanceField.clear();
            notesField.clear();
            loadVehicles();

        } catch (NumberFormatException e) {
            showAlert("Vehicle ID must be a number.");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Check console.");
        }
    }

    private void clearVehicleFields() {
        typeField.clear();
        makeField.clear();
        modelField.clear();
        priceField.clear();
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(msg);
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