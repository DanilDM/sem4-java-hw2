package org.example.service;

import org.example.client.Client;
import org.example.database.FlywayDatabase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

public class ClientService {

    public long create(String name) {
        validateName(name);

        String sql = "INSERT INTO clients(name) VALUES(?)";

        try (Connection conn = FlywayDatabase.getConnection();
            PreparedStatement stmt =
                conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, name);
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if (rs.next()) {
                return rs.getLong(1);
            }

            throw new RuntimeException("Cannot get generated id");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public String getById(long id) {
        String sql = "SELECT name FROM clients WHERE id = ?";

        try (Connection conn = FlywayDatabase.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            ResultSet rs = stmt.executeQuery();

            if (!rs.next()) {
                throw new RuntimeException("Client not found");
            }

            return rs.getString("name");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void setName(long id, String name) {
        validateName(name);

        String sql = "UPDATE clients SET name = ? WHERE id = ?";

        try (Connection conn = FlywayDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);
            stmt.setLong(2, id);

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteById(long id) {
        String sql = "DELETE FROM clients WHERE id = ?";

        try (Connection conn = FlywayDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Client> listAll() {
        String sql = "SELECT id, name FROM clients";

        List<Client> clients = new ArrayList<>();

        try (Connection conn = FlywayDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Client client = new Client();

                client.setId(rs.getLong("id"));
                client.setName(rs.getString("name"));

                clients.add(client);
            }

            return clients;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void validateName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Name is null");
        }

        if (name.length() < 2 || name.length() > 100) {
            throw new IllegalArgumentException("Invalid name length");
        }
    }
}