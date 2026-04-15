package com.example.dao;

import com.example.model.Address;
import com.example.util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.UUID;

public class AddressDao {
    public void createAddressTable() {
        String sql = """
        CREATE TABLE IF NOT EXISTS user_address (
        id UUID PRIMARY KEY,
        city VARCHAR(100),
        street VARCHAR(100),
        house INT,
        user_id UUID UNIQUE,
        FOREIGN KEY (user_id) REFERENCES users(id)
        )
        """;
        try (
                Connection conn = ConnectionManager.getConnection();
                Statement stmt = conn.createStatement()
        ) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void saveAddress(Address address) {
        String sql = "INSERT INTO user_address(id, city, street, house, user_id) VALUES(?,?,?,?,?)";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setObject(1, address.getId());
                ps.setString(2, address.getCity());
                ps.setString(3, address.getStreet());
                ps.setInt(4, address.getHouse());
                ps.setObject(5, address.getUserId());
                ps.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
        }
    }
    public void deleteByUserId(UUID userId) {

        String sql = "DELETE FROM user_address WHERE user_id = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setObject(1, userId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
