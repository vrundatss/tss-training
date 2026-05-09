package com.tss.MiniProject.FoodOrderingSystem.repository.Impl;

import com.tss.MiniProject.FoodOrderingSystem.controller.MenuInitializer;
import com.tss.MiniProject.FoodOrderingSystem.repository.FoodItemRepository;

import com.tss.MiniProject.FoodOrderingSystem.model.menu.FoodItem;
import com.tss.MiniProject.FoodOrderingSystem.config.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FoodItemRepositoryImpl implements FoodItemRepository {

    @Override
    public FoodItem findById(int foodItemId) {

        String sql = "SELECT * FROM food_item WHERE food_item_id = ?";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, foodItemId);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                throw new RuntimeException("Food item not found with ID: " + foodItemId);
            }

            if (rs.next()) {

                FoodItem item = new FoodItem();

                item.setId(String.valueOf(rs.getInt("food_item_id")));
                item.setName(rs.getString("name"));
                item.setPrice(rs.getDouble("price"));
                item.setCategoryId(rs.getInt("category_id"));
                item.setAvailable(rs.getBoolean("is_available"));

                return item;
            }

        } catch (Exception e) {
            throw new RuntimeException("Error finding food item by ID", e);
        }

        return null;
    }

    public boolean existsByName(String name) {

        String sql = "SELECT * FROM food_item WHERE name=?";

        try(Connection con = DBConnection.connect();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch(Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void save(FoodItem item) {

        String sql = """
        INSERT INTO food_item(name,price,category_id,is_available)
        VALUES (?, ?, ?, ?)
        """;

        try(Connection con = DBConnection.connect();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, item.getName());
            ps.setDouble(2, item.getPrice());
            ps.setInt(3, item.getCategoryId());
            ps.setBoolean(4, item.isAvailable());

            ps.executeUpdate();

        } catch(Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<FoodItem> findAllFoodItems() {

        List<FoodItem> list = new ArrayList<>();

        String sql = "SELECT * FROM food_item";

        try(Connection con = DBConnection.connect();
            Statement st = con.createStatement()) {

            ResultSet rs = st.executeQuery(sql);

            while(rs.next()) {

                FoodItem item = new FoodItem();

                item.setId(String.valueOf(rs.getInt("food_item_id")));
                item.setName(rs.getString("name"));
                item.setPrice(rs.getDouble("price"));
                item.setCategoryId(rs.getInt("category_id"));
                item.setAvailable(rs.getBoolean("is_available"));

                list.add(item);
            }

            if(list.isEmpty()) {
                MenuInitializer.loadDefaultMenu(); // insert default items into DB
                return findAllFoodItems(); // re-call after insertion
            }
        } catch(Exception e) {
            throw new RuntimeException(e);
        }

        return list;
    }

    @Override
    public double findPriceById(int foodItemId) {

        String sql = "SELECT price FROM food_item WHERE food_item_id = ?";

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, foodItemId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("price");
            } else {
                throw new RuntimeException("Food item not found with ID: " + foodItemId);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
