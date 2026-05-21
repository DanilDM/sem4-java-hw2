package org.example.service;

import org.example.database.Database;
import org.example.model.MaxProjectCountClient;
import org.example.model.MaxSalaryWorker;
import org.example.model.ProjectPrice;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseQueryService {

    public List<MaxProjectCountClient> findMaxProjectsClient() {
        String sql = read("sql/find_max_projects_client.sql");

        List<MaxProjectCountClient> result = new ArrayList<>();

        try (Statement st = Database.getInstance().getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                result.add(new MaxProjectCountClient(
                        rs.getString("name"),
                        rs.getInt("project_count")
                ));
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return result;
    }

    public List<MaxSalaryWorker> findMaxSalaryWorker() {
        String sql = read("sql/find_max_salary_worker.sql");

        List<MaxSalaryWorker> result = new ArrayList<>();

        try (Statement st = Database.getInstance().getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                result.add(new MaxSalaryWorker(
                        rs.getString("name"),
                        rs.getInt("salary")
                ));
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return result;
    }

    public List<ProjectPrice> findProjectPriceById(int id) {
        String sql = read("sql/project_price_by_id.sql");

        List<ProjectPrice> result = new ArrayList<>();

        try (PreparedStatement ps =
                     Database.getInstance().getConnection().prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                result.add(new ProjectPrice(
                        rs.getInt("id"),
                        rs.getInt("price")
                ));
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return result;
    }

    private String read(String path) {
        try {
            return Files.readString(Path.of(path));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {

        DatabaseQueryService service = new DatabaseQueryService();

        System.out.println(service.findMaxProjectsClient());
        System.out.println(service.findMaxSalaryWorker());
        System.out.println(service.findProjectPriceById(1));
    }
}