package com.tss.MiniProject.FoodOrderingSystem.repository.Impl;

import com.tss.MiniProject.FoodOrderingSystem.model.cart.CartItem;
import com.tss.MiniProject.FoodOrderingSystem.config.DBConnection;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.FoodItem;
import com.tss.MiniProject.FoodOrderingSystem.repository.CartItemRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CartItemRepositoryImpl implements CartItemRepository {

    @Override
    public List<CartItem> findByCartId(int cartId) {

        List<CartItem> list = new ArrayList<>();

        String sql = """
        SELECT ci.cart_item_id, ci.cart_id, ci.food_item_id, ci.quantity,
               fi.name, fi.price, fi.category_id, fi.is_available
        FROM cart_items ci
        JOIN food_item fi ON ci.food_item_id = fi.food_item_id
        WHERE ci.cart_id = ?
        """;

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cartId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                CartItem item = new CartItem();
                item.setCartItemId(rs.getInt("cart_item_id"));
                item.setCartId(rs.getInt("cart_id"));
                item.setFoodItemId(rs.getInt("food_item_id"));
                item.setQuantity(rs.getInt("quantity"));

                FoodItem food = new FoodItem();
                food.setId(String.valueOf(rs.getInt("food_item_id")));
                food.setName(rs.getString("name"));
                food.setPrice(rs.getDouble("price"));
                food.setCategoryId(rs.getInt("category_id"));
                food.setAvailable(rs.getBoolean("is_available"));

                item.setItem(food);

                item.setSubtotal(item.getQuantity() * food.getPrice());

                list.add(item);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return list;
    }

    // Add item OR update quantity (UPSERT)
    @Override
    public void addOrUpdateItem(int cartId, int foodItemId, int quantity) {

        String sql = """
            INSERT INTO cart_items(cart_id, food_item_id, quantity)
            VALUES (?, ?, ?)
            ON CONFLICT (cart_id, food_item_id)
            DO UPDATE SET quantity = cart_items.quantity + EXCLUDED.quantity
        """;

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cartId);
            ps.setInt(2, foodItemId);
            ps.setInt(3, quantity);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Update quantity
    @Override
    public void updateQuantity(int cartId, int foodItemId, int quantity) {

        String sql = "UPDATE cart_items SET quantity = ? WHERE cart_id = ? AND food_item_id = ?";

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, cartId);
            ps.setInt(3, foodItemId);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void removeItem(int cartId, int foodItemId) {

        String sql = "DELETE FROM cart_items WHERE cart_id = ? AND food_item_id = ?";

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cartId);
            ps.setInt(2, foodItemId);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void clearCart(int cartId) {

        String sql = "DELETE FROM cart_items WHERE cart_id = ?";

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cartId);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}