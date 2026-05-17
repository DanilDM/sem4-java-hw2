package org.example.service;

import org.example.database.Database;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Statement;

public class DatabasePopulateService {

    public static void main(String[] args) {
        String sql = readSql("sql/populate_db.sql");

        try (Statement statement = Database.getInstance().getConnection().createStatement()) {
            statement.execute(sql);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static String readSql(String path) {
        try {
            return Files.readString(Path.of(path));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}