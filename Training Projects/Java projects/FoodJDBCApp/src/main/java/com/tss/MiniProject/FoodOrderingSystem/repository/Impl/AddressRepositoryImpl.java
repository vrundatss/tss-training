package com.tss.MiniProject.FoodOrderingSystem.repository.Impl;
import com.tss.MiniProject.FoodOrderingSystem.model.Address.Address;
import com.tss.MiniProject.FoodOrderingSystem.config.DBConnection;
import com.tss.MiniProject.FoodOrderingSystem.repository.AddressRepository;

import java.sql.Connection;
import java.sql.*;
import java.util.*;

public class AddressRepositoryImpl implements AddressRepository {

    private static final String INSERT_ADDRESS_SQL =
            "INSERT INTO address(flat_number, area, city, pincode, customer_id) VALUES (?, ?, ?, ?, ?)";

    @Override
    public void addCustomerAddress(int customerId, Address address) {

        try(Connection conn = DBConnection.connect();
            PreparedStatement ps = conn.prepareStatement(INSERT_ADDRESS_SQL)) {

            ps.setString(1, address.getFlatNumber());
            ps.setString(2, address.getArea());
            ps.setString(3, address.getCity());
            ps.setString(4, address.getPincode());
            ps.setInt(5, customerId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Address> findByCustomerId(String customerId) {

        List<Address> addresses = new ArrayList<>();

        String sql = "SELECT * FROM address WHERE customer_id = ?";

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(customerId));

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Address address = new Address();

                address.setAddress_id(rs.getInt("address_id"));
                address.setFlatNumber(rs.getString("flat_number"));
                address.setArea(rs.getString("area"));
                address.setCity(rs.getString("city"));
                address.setPincode(rs.getString("pincode"));
                address.setCustomerId(String.valueOf(rs.getInt("customer_id")));

                addresses.add(address);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error fetching addresses", e);
        }

        return addresses;
    }

    @Override
    public Address findById(int addressId) {

        String sql = "SELECT * FROM address WHERE address_id = ?";

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, addressId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Address(
                        rs.getString("address_id"),
                        rs.getString("flat_number"),
                        rs.getString("area"),
                        rs.getString("city"),
                        rs.getString("pincode"),
                        rs.getString("customer_id")
                );
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching address by ID: " + e.getMessage());
        }

        return null;
    }
}