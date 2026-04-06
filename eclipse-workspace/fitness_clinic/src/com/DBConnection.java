package com;

import java.sql.DriverManager;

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
}
