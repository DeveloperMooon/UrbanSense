package com.urbansense.dao;

import com.urbansense.config.DBConnection;
import com.urbansense.model.Complaint;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/** Provides persistence operations for complaint records. */
public class ComplaintDAO {

    public int create(Complaint complaint) throws SQLException {
        String sql = "INSERT INTO complaints "
                + "(citizen_name, category, description, location) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, complaint.getTitle());
            statement.setString(2, complaint.getCategory());
            statement.setString(3, complaint.getDescription());
            statement.setString(4, complaint.getLocation());

            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }

        throw new SQLException(
                "Complaint was saved, but no generated ID was returned.");
    }

    public List<Complaint> findAll() throws SQLException {
        String sql = "SELECT id, citizen_name AS title, category, "
                + "description, location, status, created_at "
                + "FROM complaints ORDER BY created_at DESC";

        List<Complaint> complaints = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {

            while (results.next()) {
                Complaint complaint = new Complaint();

                complaint.setId(results.getInt("id"));
                complaint.setTitle(results.getString("title"));
                complaint.setCategory(results.getString("category"));
                complaint.setDescription(results.getString("description"));
                complaint.setLocation(results.getString("location"));
                complaint.setStatus(results.getString("status"));

                Timestamp createdAt = results.getTimestamp("created_at");
                if (createdAt != null) {
                    complaint.setCreatedAt(createdAt.toLocalDateTime());
                }

                complaints.add(complaint);
            }
        }

        return complaints;
    }

    public boolean updateStatus(int id, String status) throws SQLException {
        String sql = "UPDATE complaints SET status = ? WHERE id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, status);
            statement.setInt(2, id);

            return statement.executeUpdate() == 1;
        }
    }
}
