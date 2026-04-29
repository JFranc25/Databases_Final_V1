package service;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection connection;

    private static final String URL = "jdbc:mysql://localhost:3306/rental?serverTimezone=America/New_York";
    private static final String USER = "root";
    private static final String PASSWORD = "newpassword123";

    public static void connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to database.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}