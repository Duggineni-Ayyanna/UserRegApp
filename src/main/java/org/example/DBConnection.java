package org.example;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DBConnection {

    public Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Reads db.properties from src/main/resources (no hardcoded path needed)
            InputStream input = DBConnection.class
                    .getClassLoader()
                    .getResourceAsStream("db.properties");

            Properties properties = new Properties();
            properties.load(input);

            connection = DriverManager.getConnection(
                    properties.getProperty("url"),
                    properties.getProperty("id"),
                    properties.getProperty("password")
            );

            return connection;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
