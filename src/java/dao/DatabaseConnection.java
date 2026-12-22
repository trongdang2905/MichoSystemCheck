package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Opens the MySQL connection. Settings come from environment variables:
 * DB_URL and DB_USER are optional (local defaults), DB_PASSWORD is required.
 */
public class DatabaseConnection {

    private static final String URL = env("DB_URL", "jdbc:mysql://localhost:3306/micho_db");
    private static final String USER = env("DB_USER", "root");

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        String password = System.getenv("DB_PASSWORD");
        if (password == null) {
            throw new SQLException("Environment variable DB_PASSWORD is not set");
        }
        return DriverManager.getConnection(URL, USER, password);
    }

    private static String env(String name, String fallback) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? fallback : value;
    }
}
