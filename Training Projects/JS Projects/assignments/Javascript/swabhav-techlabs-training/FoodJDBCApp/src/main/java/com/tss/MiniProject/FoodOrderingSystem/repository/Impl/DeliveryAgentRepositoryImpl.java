package com.tss.MiniProject.FoodOrderingSystem.repository.Impl;

import com.tss.MiniProject.FoodOrderingSystem.config.DBConnection;
import com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent.DeliveryAgent;
import com.tss.MiniProject.FoodOrderingSystem.repository.DeliveryAgentRepository;
import java.sql.*;
import java.util.*;

public class DeliveryAgentRepositoryImpl implements DeliveryAgentRepository {

    @Override
    public int saveDeliveryAgent(DeliveryAgent deliveryAgent) {

        String sql = """
            INSERT INTO delivery_agent
            (name, username, password, email, phone_number, vehicle_number)
            VALUES (?, ?, ?, ?, ?, ?)
            RETURNING delivery_agent_id
            """;

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, deliveryAgent.getName());
            ps.setString(2, deliveryAgent.getUsername());
            ps.setString(3, deliveryAgent.getPassword());
            ps.setString(4, deliveryAgent.getEmail());
            ps.setString(5, deliveryAgent.getPhoneNumber());
            ps.setString(6, deliveryAgent.getVehicleNumber());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("delivery_agent_id");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }

    @Override
    public DeliveryAgent findById(String id) {

        String sql = "SELECT * FROM delivery_agent WHERE delivery_agent_id = ?";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(id));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                DeliveryAgent agent = new DeliveryAgent();

                agent.setId(String.valueOf(rs.getInt("delivery_agent_id")));
                agent.setName(rs.getString("name"));
                agent.setPhoneNumber(rs.getString("phone_number"));
                agent.setVehicleNumber(rs.getString("vehicle_number"));

                return agent;
            }

        } catch (Exception e) {
            throw new RuntimeException("Error while fetching agent", e);
        }

        return null;
    }

    @Override
    public DeliveryAgent findLeastBusyAgent() {

        String sql = """
        SELECT * FROM delivery_agent
        WHERE is_available = true
        ORDER BY delivery_count ASC
        LIMIT 1
    """;

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                DeliveryAgent agent = new DeliveryAgent();

                agent.setId(String.valueOf(rs.getInt("delivery_agent_id")));
                agent.setUsername(rs.getString("username"));
                agent.setAvailable(rs.getBoolean("is_available"));
                agent.setDeliveryCount(rs.getInt("delivery_count"));

                return agent;
            }

        } catch (Exception e) {
            throw new RuntimeException("Error while fetching least busy agent", e);
        }

        return null;
    }

    @Override
    public void updateAvailability(String agentId, boolean status) {

        String sql = "UPDATE delivery_agent SET is_available = ? WHERE delivery_agent_id = ?";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBoolean(1, status);
            ps.setInt(2, Integer.parseInt(agentId));

            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Error while updating availability", e);
        }
    }

    @Override
    public void updateEarnings(String agentId, double amount) {

        String sql = """
        UPDATE delivery_agent 
        SET earnings = earnings + ?, 
            delivery_count = delivery_count + 1 
        WHERE delivery_agent_id = ?
    """;

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setInt(2, Integer.parseInt(agentId));

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new RuntimeException("No agent found with ID: " + agentId);
            }

        } catch (Exception e) {
            throw new RuntimeException("Error updating earnings", e);
        }
    }

    @Override
    public List<DeliveryAgent> findAvailableAgents() {

        List<DeliveryAgent> list = new ArrayList<>();

        String sql = "SELECT * FROM delivery_agent WHERE is_available = true";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                DeliveryAgent agent = new DeliveryAgent();

                agent.setId(String.valueOf(rs.getInt("delivery_agent_id")));
                agent.setName(rs.getString("name"));
                agent.setPassword(rs.getString("password"));
                agent.setUsername(rs.getString("username"));
                agent.setEmail(rs.getString("email"));
                agent.setPhoneNumber(rs.getString("phone_number"));
                agent.setVehicleNumber(rs.getString("vehicle_number"));
                agent.setAvailable(rs.getBoolean("is_available"));
                agent.setEarnings(rs.getDouble("earnings"));
                agent.setDeliveryCount(rs.getInt("delivery_count"));

                list.add(agent);
            }

        } catch (Exception e) {
            throw new RuntimeException("Error fetching available agents", e);
        }

        return list;
    }

    @Override
    public double getTotalEarnings() {

        String sql = "SELECT SUM(earnings) FROM delivery_agent";

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return 0;
    }
}
