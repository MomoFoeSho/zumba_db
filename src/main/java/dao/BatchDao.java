// src/main/java/dao/BatchDao.java
package dao;

import model.Batch;        // adjust if your package differs
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BatchDao {

    public void insert(Batch b) throws SQLException {
        final String sql =
            "INSERT INTO batches(name, start_time, end_time, capacity) VALUES (?,?,?,?)";
        try (Connection c = Db.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, b.getName());
            ps.setString(2, b.getStartTime());
            ps.setString(3, b.getEndTime());
            ps.setInt(4, b.getCapacity());
            ps.executeUpdate();
        }
    }

    public void update(Batch b) throws SQLException {
        final String sql =
            "UPDATE batches SET name=?, start_time=?, end_time=?, capacity=? WHERE bid=?";
        try (Connection c = Db.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, b.getName());
            ps.setString(2, b.getStartTime());
            ps.setString(3, b.getEndTime());
            ps.setInt(4, b.getCapacity());
            ps.setInt(5, b.getBid());
            ps.executeUpdate();
        }
    }

    public void delete(int bid) throws SQLException {
        try (Connection c = Db.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM batches WHERE bid=?")) {
            ps.setInt(1, bid);
            ps.executeUpdate();
        }
    }

    public Batch findById(int bid) throws SQLException {
        try (Connection c = Db.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM batches WHERE bid=?")) {
            ps.setInt(1, bid);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Batch(
                        rs.getInt("bid"),
                        rs.getString("name"),
                        rs.getString("start_time"),
                        rs.getString("end_time"),
                        rs.getInt("capacity")
                    );
                }
            }
        }
        return null;
        }

    public List<Batch> findAll() throws SQLException {
        List<Batch> list = new ArrayList<>();
        try (Connection c = Db.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM batches ORDER BY bid DESC");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Batch(
                    rs.getInt("bid"),
                    rs.getString("name"),
                    rs.getString("start_time"),
                    rs.getString("end_time"),
                    rs.getInt("capacity")
                ));
            }
        }
        return list;
    }
}
