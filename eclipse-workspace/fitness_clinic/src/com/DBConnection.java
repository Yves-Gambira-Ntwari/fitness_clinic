package com;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.io.IOException;
import java.sql.Connection;

public class DBConnection {
	public static Connection getConnection() {
	    try {
	        Class.forName("org.mariadb.jdbc.Driver");
	        
	        
	        Connection conn =  DriverManager.getConnection(
	            "jdbc:mariadb://localhost:3306/fitness_clinic_system", "root", "");
	        System.out.print("connected");
	        return conn;
	    } catch (Exception e) {
	        throw new RuntimeException("Database connection failed!", e);
	    }
	    
	}
	
	public boolean userRegist(String fullName, String email, String password, int roleId) throws IOException{
		try {
			Class.forName("org.mariadb.jdbc.Driver");
			Connection conn = DBConnection.getConnection();
			String sql = "INSERT INTO users (full_name, email, password, role_id) VALUES (?, ?, ?, ?);";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, fullName);
			ps.setString(2, email);
			ps.setString(3, password); // In real apps, hash this!
			ps.setInt(4, roleId);
			ps.executeUpdate();
			return true;
		}catch(Exception E) {
			return false;
		}
	}
	
	public boolean userLogin(String email, String password) throws IOException{
		try {
			Class.forName("org.mariadb.jdbc.Driver");
			Connection conn = DBConnection.getConnection();
			String sql = "SELECT * FROM users WHERE email = ?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, email);
			ps.setString(2, password);
			ps.executeQuery();
			
			return true;
			
		}catch(Exception E) {
			return false;
		}
	}
}
