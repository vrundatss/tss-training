package com.tss.MiniProject.FoodOrderingSystem.controller;

import com.tss.MiniProject.FoodOrderingSystem.config.DBConnection;
import com.tss.MiniProject.FoodOrderingSystem.model.Category.ItemCategoryType;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.FoodItem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MenuInitializer {

    public static void loadDefaultMenu() {
        List<FoodItem> defaultMenu = getDefaultMenu();


        try (Connection conn = DBConnection.connect()) {
            String insertSQL = "INSERT INTO food_item(name, price, category_id, is_available) " +
                    "VALUES (?, ?, ?, ?)";

            for (FoodItem item : defaultMenu) {
                try (PreparedStatement ps = conn.prepareStatement(insertSQL)) {
                    ps.setString(1, item.getName());
                    ps.setDouble(2, item.getPrice());
                    ps.setInt(3, item.getCategoryId()); // Mapping enum to DB category_id
                    ps.setBoolean(4, true);
                    ps.executeUpdate();
                }
            }

            System.out.println("Default Menu Loaded Successfully into DB.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            System.out.println("Failed to load default menu.");
        }
    }

    private static List<FoodItem> getDefaultMenu() {
        List<FoodItem> menu = new ArrayList<>();

        // Map enums to category_id according to DB category table
        menu.add(new FoodItem("Manchurian", 220, 1));
        menu.add(new FoodItem("Paneer Butter Masala", 260, 2));
        menu.add(new FoodItem("Idli Sambar", 180, 3));
        menu.add(new FoodItem("Gujarati Thali", 200, 4));
        menu.add(new FoodItem("Pasta Alfredo", 300, 5));
        menu.add(new FoodItem("Tacos", 250, 6));
        menu.add(new FoodItem("Veg Burger", 150, 7));
        menu.add(new FoodItem("Chocolate Lava Cake", 180, 8));
        menu.add(new FoodItem("Soft Drink", 120, 9));

        return menu;
    }
}