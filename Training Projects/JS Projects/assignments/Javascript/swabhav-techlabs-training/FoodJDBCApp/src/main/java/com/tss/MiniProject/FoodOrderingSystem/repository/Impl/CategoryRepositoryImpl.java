//package com.tss.MiniProject.FoodOrderingSystem.repository.Impl;
//
//import com.tss.MiniProject.FoodOrderingSystem.model.Category.ItemCategoryType;
//import com.tss.MiniProject.FoodOrderingSystem.repository.CategoryRepository;
//
//import com.tss.MiniProject.FoodOrderingSystem.config.DBConnection;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//
//public class CategoryRepositoryImpl implements CategoryRepository {
//    public void loadCategories() {
//
//        String sql = "INSERT IGNORE INTO item_category(name) VALUES (?)";
//
//        try(Connection con = DBConnection.connect()) {
//
//            for(ItemCategoryType type : ItemCategoryType.values()) {
//
//                PreparedStatement ps = con.prepareStatement(sql);
//                ps.setString(1, type.name());
//                ps.executeUpdate();
//            }
//
//        } catch(Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
