package com;

import java.sql.DriverManager;

import java.sql.Connection;

public class DBConnection {
	public static Connection getConnection() {
	    try {
	        Class.forName("org.mariadb.jdbc.Driver");

	        return DriverManager.getConnection(
	            "jdbc:mariadb://localhost:3306/e_commerce", "root", "");

	    } catch (Exception e) {
	        throw new RuntimeException("Database connection failed!", e);
	    }
	}
}
