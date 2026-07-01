package com.quizapp.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // ---- EDIT THESE THREE VALUES FOR YOUR MYSQL SETUP ----
    private static final String URL =
            // "jdbc:mysql://localhost:3306/quiz_system?useSSL=false&serverTimezone=UTC"
            "jdbc:mysql://localhost:3306/quiz_system?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "Enter_your_rootPassword";
    // --------------------------------------------------------

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
