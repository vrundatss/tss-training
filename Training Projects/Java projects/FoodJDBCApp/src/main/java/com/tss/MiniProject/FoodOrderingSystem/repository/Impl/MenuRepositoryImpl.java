package com.tss.MiniProject.FoodOrderingSystem.repository.Impl;

import com.tss.MiniProject.FoodOrderingSystem.model.menu.FoodItem;
import com.tss.MiniProject.FoodOrderingSystem.repository.MenuRepository;
import java.sql.*;
import java.util.*;
import com.tss.MiniProject.FoodOrderingSystem.config.DBConnection;

public class MenuRepositoryImpl implements MenuRepository {

    @Override
    public FoodItem findById(int id) {

        String sql = "SELECT * FROM food_item WHERE food_item_id = ?";

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                FoodItem item = new FoodItem();
                item.setId(String.valueOf(rs.getInt("food_item_id")));
                item.setName(rs.getString("name"));
                item.setPrice(rs.getDouble("price"));
                item.setCategoryId(rs.getInt("category_id"));
                item.setAvailable(rs.getBoolean("is_available"));
                return item;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

//    @Override
//    public List<FoodItem> findAll() {
//
//        List<FoodItem> list = new ArrayList<>();
//        String sql = "SELECT * FROM food_item WHERE is_available = true";
//
//        try (Connection conn = DBConnection.connect();
//             PreparedStatement ps = conn.prepareStatement(sql);
//             ResultSet rs = ps.executeQuery()) {
//
//            while (rs.next()) {
//                list.add(new FoodItem(
//                        rs.getString("name"),
//                        rs.getDouble("price"),
//                        rs.getInt("category_id")
//                ));
//            }
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//
//        return list;
//    }
//
//    @Override
//    public List<FoodItem> findByCategory(int categoryId) {
//
//        List<FoodItem> list = new ArrayList<>();
//        String sql = "SELECT * FROM food_item WHERE category_id = ? AND is_available = true";
//
//        try (Connection conn = DBConnection.connect();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//
//            ps.setInt(1, categoryId);
//            ResultSet rs = ps.executeQuery();
//
//            while (rs.next()) {
//                list.add(new FoodItem(
//                        rs.getString("name"),
//                        rs.getDouble("price"),
//                        rs.getInt("category_id")
//                ));
//            }
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//
//        return list;
//    }

    @Override
    public void save(FoodItem item) {

        String sql = "INSERT INTO food_item(name, price, category_id, available) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, item.getName());
            ps.setDouble(2, item.getPrice());
            ps.setInt(3, item.getCategoryId());
            ps.setBoolean(4, item.isAvailable());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateAvailability(int id, boolean available) {

        String sql = "UPDATE food_item SET is_available = ? WHERE food_item_id = ?";

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBoolean(1, available);
            ps.setInt(2, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}