
package com.urbansense.dao;

import com.urbansense.config.DBConnection;
import com.urbansense.model.Complaint;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ComplaintDAO {

    public int create(Complaint complaint) throws SQLException {

        String sql = "INSERT INTO complaints " +
                "(citizen_name, category, description, location) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, complaint.getTitle());
            ps.setString(2, complaint.getCategory());
            ps.setString(3, complaint.getDescription());
            ps.setString(4, complaint.getLocation());

            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }

        return -1;
    }

    public List<Complaint> findAll() throws SQLException {

        String sql = "SELECT id, citizen_name AS title, category, " +
                "description, location, status, created_at " +
                "FROM complaints ORDER BY created_at DESC";

        List<Complaint> complaints = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Complaint c = new Complaint();

                c.setId(rs.getInt("id"));
                c.setTitle(rs.getString("title"));
                c.setCategory(rs.getString("category"));
                c.setDescription(rs.getString("description"));
                c.setLocation(rs.getString("location"));
                c.setStatus(rs.getString("status"));

                Timestamp timestamp = rs.getTimestamp("created_at");

                if (timestamp != null) {
                    c.setCreatedAt(timestamp.toLocalDateTime());
                }

                complaints.add(c);
            }
        }

        return complaints;
    }

    public boolean updateStatus(int id, String status)
            throws SQLException {

        String sql = "UPDATE complaints SET status = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, id);

            return ps.executeUpdate() == 1;
        }
    }
}
