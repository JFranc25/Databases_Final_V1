package service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import models.User;

public class AuthService {

    public static ResultSet login(String username, String password) {
        try {
            PreparedStatement ps = DBConnection.connection.prepareStatement(
                    "SELECT * FROM users WHERE username=? AND password=?"
            );

            ps.setString(1, username);
            ps.setString(2, password);

            return ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void register(String username, String password, String name, String contact) {
        try {
            PreparedStatement ps = DBConnection.connection.prepareStatement(
                    "INSERT INTO users (username, password, full_name, contact_info, role) VALUES (?, ?, ?, ?, 'customer')"
            );

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, name);
            ps.setString(4, contact);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void createEmployee(String username, String password, String name) {
        try {
            PreparedStatement ps = DBConnection.connection.prepareStatement(
                    "INSERT INTO users (username, password, full_name, role) VALUES (?, ?, ?, 'employee')"
            );

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, name);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ResultSet getUserInfo(int userId) {
        try {
            PreparedStatement ps = DBConnection.connection.prepareStatement(
                    "SELECT username, full_name, contact_info FROM users WHERE user_id=?"
            );
            ps.setInt(1, userId);
            return ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void updateProfile(int userId, String name, String contact) {
        try {
            PreparedStatement ps = DBConnection.connection.prepareStatement(
                    "UPDATE users SET full_name=?, contact_info=? WHERE user_id=?"
            );
            ps.setString(1, name);
            ps.setString(2, contact);
            ps.setInt(3, userId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // ADMIN METHODS (FIX)
    // =========================

    public static List<User> getAllUsers() {
        List<User> list = new ArrayList<>();

        try (Statement stmt = DBConnection.connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM users")) {

            while (rs.next()) {
                list.add(new User(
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

    public static void updateUser(int id, String name, String contact) {
        try {
            PreparedStatement ps = DBConnection.connection.prepareStatement(
                    "UPDATE users SET full_name=?, contact_info=? WHERE user_id=?"
            );
            ps.setString(1, name);
            ps.setString(2, contact);
            ps.setInt(3, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteUser(int id) {
        try {
            PreparedStatement ps = DBConnection.connection.prepareStatement(
                    "DELETE FROM users WHERE user_id=?"
            );
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}