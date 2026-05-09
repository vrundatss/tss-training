package com.tss.MiniProject.FoodOrderingSystem.repository.Impl;

import com.tss.MiniProject.FoodOrderingSystem.model.order.OrderItem;
import com.tss.MiniProject.FoodOrderingSystem.repository.OrderItemRepository;
import com.tss.MiniProject.FoodOrderingSystem.config.DBConnection;

import java.sql.SQLException;
import java.util.*;
import java.sql.*;
import java.sql.PreparedStatement;

public class OrderItemRepositoryImpl implements OrderItemRepository {

    @Override
    public void save(int orderId, int foodItemId, int quantity, double price) {

        String sql = """
            INSERT INTO order_items (order_id, food_item_id, quantity, price)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);
            ps.setInt(2, foodItemId);
            ps.setInt(3, quantity);
            ps.setDouble(4, price);

            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Error saving order item", e);
        }
    }

//    @Override
//    public void deleteByOrderId(Integer orderId) {
//
//        String sql = "DELETE FROM order_items WHERE order_id=?";
//
//        try (Connection con = DBConnection.connect();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setString(1, String.valueOf(orderId));
//
//            ps.executeUpdate();
//
//        } catch (Exception e) {
//            throw new RuntimeException("Error deleting order items", e);
//        }
//    }

    @Override
    public List<OrderItem> findByOrderId(Integer orderId) {

        List<OrderItem> items = new ArrayList<>();

        String sql = """
        SELECT oi.*, f.name
        FROM order_items oi
        JOIN food_item f ON oi.food_item_id = f.food_item_id
        WHERE oi.order_id = ?
    """;

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                OrderItem item = new OrderItem();

                item.setOrderItemId(rs.getInt("order_item_id"));
                item.setOrderId(rs.getInt("order_id"));
                item.setFoodItemId(rs.getInt("food_item_id"));
                item.setQuantity(rs.getInt("quantity"));
                item.setPrice(rs.getDouble("price"));

                // Optional (for invoice display)
                item.setFoodName(rs.getString("name"));

                items.add(item);
            }

        }  catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return items;
    }

    @Override
    public List<Map.Entry<String, Integer>> getTopSellingItems(int limit) {

        List<Map.Entry<String, Integer>> result = new ArrayList<>();

        String sql = """
        SELECT name, SUM(quantity) as total_qty
        FROM order_items 
        JOIN food_item USING(food_item_id) 
        GROUP BY name
        ORDER BY total_qty DESC
        LIMIT ?
    """;

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, limit);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String name = rs.getString("name");
                int qty = rs.getInt("total_qty");

                result.add(Map.entry(name, qty));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return result;
    }

    @Override
    public List<Map.Entry<String, Integer>> getTopCustomers(int limit) {

        List<Map.Entry<String, Integer>> result = new ArrayList<>();

        String sql = """
        SELECT customer_id, COUNT(*) as total_orders
        FROM orders
        GROUP BY customer_id
        ORDER BY total_orders DESC
        LIMIT ?
    """;

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, limit);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String customerId = rs.getString("customer_id");
                int count = rs.getInt("total_orders");

                result.add(Map.entry(customerId, count));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return result;
    }
}