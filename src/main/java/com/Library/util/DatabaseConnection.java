package com.Library.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

	private static final String URL = "jdbc:postgresql://localhost:5433/Library_db";

	private static final String USER = "postgres";

	// Enter your own PostgreSQL password here
	private static final String PASSWORD = "12345";

	public static Connection getConnection() {

		Connection con = null;

		try {

			Class.forName("org.postgresql.Driver");

			con = DriverManager.getConnection(URL, USER, PASSWORD);

			System.out.println("Database Connected Successfully!");
			return con;

		} catch (Exception e) {
			System.out.println("Database Connection Failed!");
			e.printStackTrace();
		
			return null;
		}
	}
}
