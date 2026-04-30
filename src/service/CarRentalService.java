package service;

import models.Vehicle;
import models.Reservation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

import java.time.LocalDate;

public class CarRentalService {

    public static List<Vehicle> getAvailableVehicles() {
        List<Vehicle> list = new ArrayList<>();

        String sql = "SELECT * FROM vehicles WHERE status='available'";

        try (Statement stmt = DBConnection.connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Vehicle(
                        rs.getInt("vehicle_id"),
                        rs.getString("make"),
                        rs.getString("model"),
                        rs.getString("type"),
                        rs.getDouble("price_per_day"),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public static void makeReservation(int customerId, int vehicleId, LocalDate start, LocalDate end) {

        try {
            PreparedStatement check = DBConnection.connection.prepareStatement(
                    "SELECT status FROM vehicles WHERE vehicle_id=?"
            );
            check.setInt(1, vehicleId);
            ResultSet rs = check.executeQuery();

            if (!rs.next()) {
                System.out.println("Vehicle not found.");
                return;
            }

            if (!rs.getString("status").equals("available")) {
                System.out.println("Vehicle is not available.");
                return;
            }

            PreparedStatement ps = DBConnection.connection.prepareStatement(
                    "INSERT INTO reservations (customer_id, vehicle_id, start_date, end_date, status) VALUES (?, ?, ?, ?, ?)"
            );

            ps.setInt(1, customerId);
            ps.setInt(2, vehicleId);

            // FIXED HERE
            ps.setDate(3, java.sql.Date.valueOf(start));
            ps.setDate(4, java.sql.Date.valueOf(end));

            ps.setString(5, "confirmed");

            ps.executeUpdate();

            PreparedStatement update = DBConnection.connection.prepareStatement(
                    "UPDATE vehicles SET status='rented' WHERE vehicle_id=?"
            );
            update.setInt(1, vehicleId);
            update.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Reservation> getReservations(int userId) {
        List<Reservation> list = new ArrayList<>();

        String sql = "SELECT * FROM reservations WHERE customer_id=?";

        try (PreparedStatement ps = DBConnection.connection.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Reservation(
                        rs.getInt("reservation_id"),
                        rs.getInt("vehicle_id"),
                        rs.getDate("start_date").toLocalDate(),
                        rs.getDate("end_date").toLocalDate(),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public static void cancelReservation(int reservationId) {

        try {
            PreparedStatement getVehicle = DBConnection.connection.prepareStatement(
                    "SELECT vehicle_id FROM reservations WHERE reservation_id=?"
            );
            getVehicle.setInt(1, reservationId);
            ResultSet rs = getVehicle.executeQuery();

            int vehicleId = -1;
            if (rs.next()) {
                vehicleId = rs.getInt("vehicle_id");
            }

            PreparedStatement cancel = DBConnection.connection.prepareStatement(
                    "UPDATE reservations SET status='cancelled' WHERE reservation_id=?"
            );
            cancel.setInt(1, reservationId);
            cancel.executeUpdate();

            if (vehicleId != -1) {
                PreparedStatement updateVehicle = DBConnection.connection.prepareStatement(
                        "UPDATE vehicles SET status='available' WHERE vehicle_id=?"
                );
                updateVehicle.setInt(1, vehicleId);
                updateVehicle.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void addVehicle(String type, String make, String model, double price) {
        try {
            PreparedStatement ps = DBConnection.connection.prepareStatement(
                    "INSERT INTO vehicles (type, make, model, price_per_day, status) VALUES (?, ?, ?, ?, 'available')"
            );

            ps.setString(1, type);
            ps.setString(2, make);
            ps.setString(3, model);
            ps.setDouble(4, price);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static List<Reservation> getRentalHistory(int userId) {
        List<Reservation> list = new ArrayList<>();

        String sql = "SELECT * FROM rentals WHERE customer_id=?";

        try (PreparedStatement ps = DBConnection.connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Reservation(
                        rs.getInt("rental_id"),
                        rs.getInt("vehicle_id"),
                        rs.getDate("pickup_date").toLocalDate(),
                        rs.getDate("return_date").toLocalDate(),
                        "completed"
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public static List<Vehicle> getAllVehicles() {
        List<Vehicle> list = new ArrayList<>();

        String sql = "SELECT * FROM vehicles";

        try (Statement stmt = DBConnection.connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Vehicle(
                        rs.getInt("vehicle_id"),
                        rs.getString("make"),
                        rs.getString("model"),
                        rs.getString("type"),
                        rs.getDouble("price_per_day"),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public static void updateVehiclePrice(int vehicleId, double price) {
        try {
            PreparedStatement ps = DBConnection.connection.prepareStatement(
                    "UPDATE vehicles SET price_per_day=? WHERE vehicle_id=?"
            );
            ps.setDouble(1, price);
            ps.setInt(2, vehicleId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void setMaintenance(int vehicleId, int employeeId, String notes) {
        try {
            // 1. Update vehicle status
            PreparedStatement update = DBConnection.connection.prepareStatement(
                    "UPDATE vehicles SET status='maintenance' WHERE vehicle_id=?"
            );
            update.setInt(1, vehicleId);
            update.executeUpdate();

            // 2. Insert maintenance record
            PreparedStatement insert = DBConnection.connection.prepareStatement(
                    "INSERT INTO maintenance (vehicle_id, employee_id, service_date, notes) VALUES (?, ?, CURRENT_DATE, ?)"
            );

            insert.setInt(1, vehicleId);
            insert.setInt(2, employeeId);
            insert.setString(3, notes);

            insert.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static List<models.User> getAllCustomers() {
        List<models.User> list = new ArrayList<>();

        String sql = "SELECT * FROM users WHERE role='customer'";

        try (Statement stmt = DBConnection.connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new models.User(
                        rs.getInt("user_id"),
                        rs.getString("username"),
                        rs.getString("role"),
                        rs.getString("full_name"),
                        rs.getString("contact_info")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public static List<Reservation> getCustomerReservations(int userId) {
        List<Reservation> list = new ArrayList<>();

        String sql = "SELECT * FROM reservations WHERE customer_id=?";

        try (PreparedStatement ps = DBConnection.connection.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Reservation(
                        rs.getInt("reservation_id"),
                        rs.getInt("vehicle_id"),
                        rs.getDate("start_date").toLocalDate(),
                        rs.getDate("end_date").toLocalDate(),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public static void deleteVehicle(int id) {
        try {
            PreparedStatement ps = DBConnection.connection.prepareStatement(
                    "DELETE FROM vehicles WHERE vehicle_id=?"
            );
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}