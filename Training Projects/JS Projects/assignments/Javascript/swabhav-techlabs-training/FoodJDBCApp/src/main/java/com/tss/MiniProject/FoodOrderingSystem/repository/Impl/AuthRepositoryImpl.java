package com.tss.MiniProject.FoodOrderingSystem.repository.Impl;

import com.tss.MiniProject.FoodOrderingSystem.config.DBConnection;
import com.tss.MiniProject.FoodOrderingSystem.model.Admin.Admin;
import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
import com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent.DeliveryAgent;
import com.tss.MiniProject.FoodOrderingSystem.model.User.AbstractUser;
import com.tss.MiniProject.FoodOrderingSystem.model.User.UserRole;
import com.tss.MiniProject.FoodOrderingSystem.repository.AuthRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AuthRepositoryImpl implements AuthRepository {

    @Override
    public AbstractUser findByUsernameAndPassword(UserRole role, String username, String password) {

        String table = role.getTableName();

        String sql = "SELECT * FROM " + table + " WHERE username=? AND password=?";

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                switch (role) {

                    case CUSTOMER -> {
                        Customer customer = new Customer(rs.getString("name"),
                                rs.getString("username"),
                                rs.getString("password"),
                                rs.getString("email"),
                                rs.getString("phone_number"));

                        customer.setId(String.valueOf(rs.getInt("customer_id")));
                        customer.setName(rs.getString("name"));
                        customer.setUsername(rs.getString("username"));
                        customer.setEmail(rs.getString("email"));
                        customer.setPassword(rs.getString("password"));
                        customer.setPhoneNumber(rs.getString("phone_number"));
                        return customer;
                    }

                    case ADMIN -> {
                        Admin admin = new Admin();
                        admin.setId(String.valueOf(rs.getInt("admin_id")));
                        admin.setName(rs.getString("name"));
                        admin.setUsername(rs.getString("username"));
                        admin.setEmail(rs.getString("email"));
                        admin.setPassword(rs.getString("password"));
                        return admin;
                    }

                    case DELIVERY_AGENT -> {
                        DeliveryAgent agent = new DeliveryAgent();
                        agent.setId(String.valueOf(rs.getInt("delivery_agent_id")));
                        agent.setName(rs.getString("name"));
                        agent.setUsername(rs.getString("username"));
                        agent.setEmail(rs.getString("email"));
                        agent.setPassword(rs.getString("password"));
                        agent.setPhoneNumber(rs.getString("phone_number"));
                        agent.setVehicleNumber(rs.getString("vehicle_number"));
                        agent.setAvailable(rs.getBoolean("is_available"));
                        agent.setEarnings(rs.getDouble("earnings"));
                        agent.setDeliveryCount(rs.getInt("delivery_count"));
                        return agent;
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}