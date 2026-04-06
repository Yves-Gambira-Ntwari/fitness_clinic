package com;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.io.IOException;

public class DBConnection {

    public static Connection getConnection() {
        try {
            Class.forName("org.mariadb.jdbc.Driver"); // only once
            Connection conn = DriverManager.getConnection(
                    "jdbc:mariadb://localhost:3306/fitness_clinic_system",
                    "root", "");
            System.out.println("Database connected");
            return conn;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Database connection failed!", e);
        }
    }

    public boolean userRegist(String fullName, String email, String password, int roleId) throws IOException {
        try {
            Connection conn = getConnection();
            String sql = "INSERT INTO users (full_name, email, password, role_id) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, fullName.trim());
            ps.setString(2, email.trim());
            ps.setString(3, password.trim()); // For learning only, hash in real app
            ps.setInt(4, roleId);
            ps.executeUpdate();
            ps.close();
            conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public User userLogin(String email, String password) throws IOException {
        User user = null;
        try {
            Connection conn = getConnection();
            String sql = "SELECT * FROM users WHERE email = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, email.trim());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String dbPassword = rs.getString("password").trim();
                if (dbPassword.equals(password.trim())) {
                    int id = rs.getInt("id");
                    String fullName = rs.getString("full_name");
                    int roleId = rs.getInt("role_id");

                    user = new User(id, fullName, email, dbPassword, roleId);
                }
            }

            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }
}