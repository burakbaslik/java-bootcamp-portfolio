package com.example.obssweektwo.PartFour.ContactManagmentSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {
    public static Connection getConnection() throws SQLException {
        String url = System.getenv("DB_URL");
        if (url == null) {
            url = "jdbc:mysql://localhost:3306/users"; // Default for local dev if env not set
        }

        String user = System.getenv("DB_USER");
        if (user == null) {
            user = "root";
        }

        String password = System.getenv("DB_PASSWORD");
        if (password == null) {
            // throw new RuntimeException("DB_PASSWORD environment variable not set");
            password = ""; // Or handle as appropriate, but avoiding hardcoded 1234 in public repo
        }

        return DriverManager.getConnection(url, user, password);
    }
}
