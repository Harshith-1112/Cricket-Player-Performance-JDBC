package com.codegnan.factory;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Factory class — responsible for creating and providing
// database Connection objects to DAO classes.

public class ConnectionFactory {

    // Database connection details
    private static final String URL = "jdbc:mysql://localhost:3306/jfs44";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Harshi@Ps18";

    // Static method — returns Connection object
    // Used by DAO classes to connect with database
    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
