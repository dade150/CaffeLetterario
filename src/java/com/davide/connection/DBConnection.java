package com.davide.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/caffe_letterario?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String DEFAULT_USER = "caffe_user";

    public static Connection getConnection() throws SQLException {
        String dbUrl = envOrDefault("DB_URL", DEFAULT_URL);
        String dbUser = envOrDefault("DB_USER", DEFAULT_USER);
        String dbPassword = System.getenv("DB_PASSWORD");

        if (dbPassword == null || dbPassword.isBlank()) {
            throw new SQLException("Variabile d'ambiente DB_PASSWORD non configurata.");
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver JDBC MySQL non trovato nel classpath di Tomcat.", e);
        }

        return DriverManager.getConnection(dbUrl, dbUser, dbPassword);
    }

    private static String envOrDefault(String key, String fallback) {
        String value = System.getenv(key);
        return (value != null && !value.isBlank()) ? value : fallback;
    }
}
