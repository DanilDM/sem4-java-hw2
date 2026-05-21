package org.example.database;

import org.flywaydb.core.Flyway;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class FlywayDatabase {
    private static final String URL = "jdbc:h2:./testdb2";

    static {
        Flyway flyway = Flyway.configure()
            .dataSource(URL, null, null)
            .load();

        flyway.migrate();
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}