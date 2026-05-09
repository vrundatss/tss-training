package com.tss.MiniProject.FoodOrderingSystem.repository.Impl;

import com.tss.MiniProject.FoodOrderingSystem.model.order.Order;
import com.tss.MiniProject.FoodOrderingSystem.model.order.OrderStatus;
import com.tss.MiniProject.FoodOrderingSystem.repository.OrderRepository;
import com.tss.MiniProject.FoodOrderingSystem.config.DBConnection;
import com.tss.MiniProject.FoodOrderingSystem.service.NotificationService;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderRepositoryImpl implements OrderRepository {

//    private NotificationService notificationService = new NotificationService();
    @Override
    public int save(Order order) {

        String sql = """
            INSERT INTO orders
            (customer_id, delivery_agent_id, delivery_address_id,
             total_amount, final_amount, order_status, created_at)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            RETURNING order_id
            """;

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(order.getCustomerId()));

            if (order.getDeliveryAgentId() != null) {
                ps.setInt(2, Integer.parseInt(order.getDeliveryAgentId()));
            } else {
                ps.setNull(2, Types.INTEGER);
            }

            // address
            ps.setInt(3, order.getDeliveryAddressId());

            ps.setDouble(4, order.getTotalAmount());
            ps.setDouble(5, order.getFinalAmount());

            ps.setString(6, order.getStatus().name());

            if (order.getCreatedAt() != null) {
                ps.setTimestamp(7, Timestamp.valueOf(order.getCreatedAt()));
            } else {
                ps.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
            }

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("order_id");
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error saving order", e);
        }

        return order.getOrderId();
    }

    @Override
    public Order findById(Integer id) {

        String sql = "SELECT * FROM orders WHERE order_id = ?";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Row found for Order ID: " + id);

                return mapRow(rs);
            } else {
                System.out.println("No order found for ID: " + id);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
            throw new RuntimeException("Error finding order", e);
        }

        return null;
    }

    @Override
    public List<Order> findByCustomerId(String customerId) {

        List<Order> orders = new ArrayList<>();

        String sql = "SELECT * FROM orders WHERE customer_id = ? ORDER BY created_at";

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(customerId));
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Order order = new Order();

                order.setOrderId(rs.getInt("order_id"));
                order.setCustomerId(String.valueOf(rs.getInt("customer_id")));
                order.setDeliveryAgentId(String.valueOf( rs.getObject("delivery_agent_id")));
                order.setDeliveryAddressId( rs.getInt("delivery_address_id"));
                order.setFinalAmount(rs.getDouble("final_amount"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setStatus(OrderStatus.valueOf(rs.getString("order_status")));
                order.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

                orders.add(order);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return orders;
    }

    @Override
    public List<Order> findAll() {

        List<Order> list = new ArrayList<>();

        String sql = "SELECT * FROM orders";

        try (Connection con = DBConnection.connect();
             Statement st = con.createStatement()) {

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (Exception e) {
            throw new RuntimeException("Error while fetching all orders...", e);
        }

        return list;
    }


    @Override
    public void updateStatus(Integer orderId, OrderStatus status) {

        String sql = "UPDATE orders SET order_status=? WHERE order_id=?";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status.name());
            ps.setInt(2, orderId);

            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Error updating status", e);
        }
    }

    public void assignAgent(Integer orderId, String agentId) {

        String sql = "UPDATE orders SET delivery_agent_id = ? WHERE order_id = ?";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(agentId));
            ps.setInt(2, orderId);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new RuntimeException("No order found to assign.");
            }

            Order order = findById(orderId);

            System.out.println("Agent assigned successfully!");

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error assigning agent", e);
        }
    }

    @Override
    public void delete(Integer orderId) {

        String sql = "DELETE FROM orders WHERE order_id=?";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);
            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Error deleting order", e);
        }
    }

    // mapping
    private Order mapRow(ResultSet rs) throws SQLException {

        Order order = new Order();

        order.setOrderId(rs.getInt("order_id"));
        order.setCustomerId(String.valueOf(rs.getInt("customer_id")));
//        order.setDiscountId((Integer) rs.getObject("discount_id"));

        Object agentId = rs.getObject("delivery_agent_id");
        order.setDeliveryAgentId(agentId != null ? agentId.toString() : null);

        order.setDeliveryAddressId(rs.getInt("delivery_address_id"));
        order.setTotalAmount(rs.getDouble("total_amount"));
        order.setFinalAmount(rs.getDouble("final_amount"));

        order.setStatus(OrderStatus.valueOf(rs.getString("order_status")));

        Timestamp ts = rs.getTimestamp("created_at");
        if (ts != null) {
            order.setCreatedAt(ts.toLocalDateTime());
        }

        return order;
    }

    @Override
    public List<Order> findByAgentId(int agentId) {

        List<Order> list = new ArrayList<>();

        String sql = "SELECT * FROM orders WHERE delivery_agent_id=?";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, agentId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (Exception e) {
            throw new RuntimeException("Error fetching agent orders", e);
        }

        return list;
    }

    @Override
    public List<Order> findByAgentIdAndStatus(String agentId, OrderStatus status) {

        List<Order> list = new ArrayList<>();

        String sql = "SELECT * FROM orders WHERE delivery_agent_id = ? AND order_status = ?";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(agentId));
            ps.setString(2, status.name());

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error fetching filtered orders", e);
        }

        return list;
    }

    @Override
    public void removeOrder(Integer orderId) {

        String deleteItems = "DELETE FROM order_items WHERE order_id = ?";
        String deleteOrder = "DELETE FROM orders WHERE order_id = ?";

        try (Connection conn = DBConnection.connect()) {

            conn.setAutoCommit(false);

            try (PreparedStatement ps1 = conn.prepareStatement(deleteItems);
                 PreparedStatement ps2 = conn.prepareStatement(deleteOrder)) {

                ps1.setInt(1, orderId);
                ps1.executeUpdate();

                ps2.setInt(1, orderId);
                ps2.executeUpdate();

                conn.commit();

            } catch (Exception e) {
                conn.rollback();
                throw new RuntimeException(e);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean existsActiveOrders(String agentId) {

        String sql = """
        SELECT 1 FROM orders
        WHERE delivery_agent_id = ?
        AND order_status IN ('ASSIGNED', 'OUT_FOR_DELIVERY')
        LIMIT 1
    """;

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(agentId));

            ResultSet rs = ps.executeQuery();

            return rs.next(); // true if any active order exists

        } catch (Exception e) {
            throw new RuntimeException("Error checking active orders", e);
        }
    }
}