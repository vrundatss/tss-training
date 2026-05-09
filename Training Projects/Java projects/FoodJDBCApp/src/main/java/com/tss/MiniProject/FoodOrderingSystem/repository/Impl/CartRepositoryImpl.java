package com.tss.MiniProject.FoodOrderingSystem.repository.Impl;

import com.tss.MiniProject.FoodOrderingSystem.model.cart.Cart;
import com.tss.MiniProject.FoodOrderingSystem.config.DBConnection;
import com.tss.MiniProject.FoodOrderingSystem.model.cart.CartItem;
import com.tss.MiniProject.FoodOrderingSystem.repository.CartRepository;

import java.sql.*;
import java.util.*;

public class CartRepositoryImpl implements CartRepository {

    @Override
    public Cart findByCustomerId(int customerId) {
        String sql = "SELECT * FROM cart WHERE customer_id = ?";

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, customerId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Cart cart = new Cart();
                cart.setCartId(rs.getInt("cart_id"));
                cart.setCustomerId(String.valueOf(rs.getInt("customer_id")));
                return cart;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    @Override
    public int createCart(String customerId) {

        String sql = "INSERT INTO cart(customer_id) VALUES (?) RETURNING cart_id";

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(customerId));
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("cart_id");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        throw new RuntimeException("Cart creation failed");
    }

    @Override
    public List<CartItem> viewCart(String customerId) {

        List<CartItem> list = new ArrayList<>();

        String sql = """
        SELECT ci.food_item_id, f.name, f.price, ci.quantity
        FROM cart c
        JOIN cart_items ci ON c.cart_id = ci.cart_id
        JOIN food_item f ON ci.food_item_id = f.food_item_id
        WHERE c.customer_id = ?
    """;

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(customerId)); // ✅ important

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                CartItem item = new CartItem();

                int foodId = rs.getInt("food_item_id");
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                int qty = rs.getInt("quantity");

                item.setFoodItemId(foodId);
                item.setFoodName(name);
                item.setPrice(price);
                item.setQuantity(qty);

                list.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error fetching cart", e);
        }

        return list;
    }
}