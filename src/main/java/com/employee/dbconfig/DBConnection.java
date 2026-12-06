
package com.employee.dbconfig;

import com.employee.exception.DatabaseConfigurationException;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {

        Properties properties = loadProperties();

        String url = properties.getProperty("db.url");
        String username = properties.getProperty("db.username");
        String password = properties.getProperty("db.password");

        if (url == null || username == null || password == null
                || url.isBlank() || username.isBlank()) {
            throw new DatabaseConfigurationException(
                    "Missing or empty database configuration properties."
            );
        }

        return DriverManager.getConnection(url, username, password);
    }

    private static Properties loadProperties() {

        Properties properties = new Properties();

        String configPath = System.getProperty(
                "db.config", "env.properties"
        );

        try (InputStream input =
                     Files.newInputStream(Path.of(configPath))) {

            properties.load(input);

        } catch (IOException e) {

            throw new DatabaseConfigurationException(
                    "Unable to load database configuration from: "
                            + configPath, e
            );
        }

        return properties;
    }
}
