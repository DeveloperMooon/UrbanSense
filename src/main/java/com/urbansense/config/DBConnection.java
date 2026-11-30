
package com.urbansense.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Creates JDBC connections using local environment configuration. */
public final class DBConnection {

    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/urbansense?useSSL=false&serverTimezone=UTC";

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC driver not found.", e);
        }

        String url = System.getenv().getOrDefault("URBANSENSE_DB_URL", DEFAULT_URL);
        String user = System.getenv().getOrDefault("URBANSENSE_DB_USER", "root");
        String password = System.getenv().getOrDefault("URBANSENSE_DB_PASSWORD", "");

        return DriverManager.getConnection(url, user, password);
    }
}
