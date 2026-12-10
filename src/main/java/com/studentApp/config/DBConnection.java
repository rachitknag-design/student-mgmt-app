package com.studentApp.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static final String URL =
            "jdbc:postgresql://localhost:5432/studentDB";
    private static final String USERNAME = "postgres";

    private static final String PASSWORD = "YourNewPassword123";

    public static Connection getConnection() {


        Connection conn = null;
        try {
            Class.forName("org.postgresql.Driver");
            conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch(Exception e) {
            System.out.println("Error connecting to database.");
        }

        return conn;
    }
}
