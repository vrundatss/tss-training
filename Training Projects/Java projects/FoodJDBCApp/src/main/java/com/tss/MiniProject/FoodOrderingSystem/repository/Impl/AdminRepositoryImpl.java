package com.tss.MiniProject.FoodOrderingSystem.repository.Impl;

import com.tss.MiniProject.FoodOrderingSystem.config.DBConnection;
import com.tss.MiniProject.FoodOrderingSystem.model.Category.Category;
import com.tss.MiniProject.FoodOrderingSystem.model.Category.ItemCategoryType;
import com.tss.MiniProject.FoodOrderingSystem.repository.AdminRepository;
import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
import com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent.DeliveryAgent;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminRepositoryImpl implements AdminRepository {

    private final Connection conn;
    public AdminRepositoryImpl() {
        conn = DBConnection.connect();
    }

    public List<DeliveryAgent> findAllAgents() {

        List<DeliveryAgent> list = new ArrayList<>();

        String sql = "SELECT * FROM delivery_agent";

        try (Statement st = conn.createStatement()) {

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                DeliveryAgent agent =
                        new DeliveryAgent(
                                rs.getString("name"),
                                rs.getString("username"),
                                rs.getString("password"),
                                rs.getString("email"),
                                rs.getString("phone_number"),
                                rs.getString("vehicle_number")
                        );

                agent.setId(String.valueOf(rs.getInt("delivery_agent_id")));
                agent.setEarnings(rs.getDouble("earnings"));
                agent.setDeliveryCount(rs.getInt("delivery_count"));
                list.add(agent);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<Customer> findAllCustomers() {

        List<Customer> customerList = new ArrayList<>();

        String sql = "SELECT * FROM customer";

        try (Statement st = conn.createStatement()) {

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Customer c =
                        new Customer(
                                rs.getString("name"),
                                rs.getString("username"),
                                rs.getString("password"),
                                rs.getString("email"),
                                rs.getString("phone_number")
                        );

                c.setId(String.valueOf(rs.getInt("customer_id")));
                customerList.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return customerList;
    }

    public void insertCategory(String category) {

        String sql =
                "INSERT INTO category(category_name) VALUES (?)";

        try (PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setString(1, category);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public double getTotalRevenue() {

        String sql =
                "SELECT SUM(final_amount) FROM orders";

        try (Statement st = conn.createStatement()) {

            ResultSet rs = st.executeQuery(sql);

            if (rs.next())
                return rs.getDouble(1);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return 0;
    }

    public List<String> listOfCategory() {

        List<String> categories = new ArrayList<>();

        String sql = "SELECT category_name FROM category ORDER BY category_name";

        try (Statement st = conn.createStatement()) {

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                categories.add(rs.getString("category_name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return categories;
    }

    @Override
    public void loadDefaultCategories() {

        String checkSql = "SELECT COUNT(*) FROM category WHERE category_name = ?";
        String insertSql = "INSERT INTO category(category_name) VALUES (?)";

        try {

            for (ItemCategoryType type : ItemCategoryType.values()) {

                PreparedStatement checkStmt = conn.prepareStatement(checkSql);
                checkStmt.setString(1, type.name());

                ResultSet rs = checkStmt.executeQuery();
                rs.next();

                if (rs.getInt(1) == 0) {

                    PreparedStatement insertStmt = conn.prepareStatement(insertSql);
                    insertStmt.setString(1, type.name());

                    insertStmt.executeUpdate();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}