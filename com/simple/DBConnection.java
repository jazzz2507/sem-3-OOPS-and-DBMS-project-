package com.simple;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnection {

    // Database configuration constants
    private static final String URL = "jdbc:mysql://localhost:3306/simple_railway";
    private static final String USER = "root";       
    private static final String PASSWORD = System.getenv("DB_PASSWORD") != null 
        ? System.getenv("DB_PASSWORD") 
        : "YOUR_MYSQL_PASSWORD";   

    // OOPs: Encapsulation - Private constructor prevents outside classes from instantiating this utility class
    private DBConnection() {
    }

    // OOPs: Abstraction - Exposes a simple static method to get a connection while hiding low-level details
    public static Connection getConnection() throws SQLException {
        try {
            // Load the MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found! Make sure mysql-connector-j.jar is in your classpath.");
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

