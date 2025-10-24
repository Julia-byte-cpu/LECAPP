package com.example.lec;

import java.sql.*;

public class database {

    private static final String URL = "jdbc:mysql://localhost:3306/lec_app";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static boolean registerUser(String username, String password, String gender, String position,
                                       String address, String idNumber, String meterNumber) {
        String sql = "INSERT INTO users (username, password, gender, position, address, id_number, meter_number) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, gender);
            stmt.setString(4, position);
            stmt.setString(5, address);
            stmt.setString(6, idNumber);
            stmt.setString(7, meterNumber);

            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean checkLogin(String username, String password, String position) {
        String sql = "SELECT * FROM users WHERE username=? AND password=? AND position=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, position);

            ResultSet rs = stmt.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
