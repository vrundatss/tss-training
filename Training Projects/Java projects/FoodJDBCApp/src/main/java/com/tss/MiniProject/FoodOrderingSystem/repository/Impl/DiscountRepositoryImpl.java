package com.tss.MiniProject.FoodOrderingSystem.repository.Impl;

import com.tss.MiniProject.FoodOrderingSystem.model.discount.Discount;
import com.tss.MiniProject.FoodOrderingSystem.model.discount.DiscountType;
import com.tss.MiniProject.FoodOrderingSystem.repository.DiscountRepository;
import java.util.*;
import java.sql.Date;
import java.sql.*;
import java.time.*;
import com.tss.MiniProject.FoodOrderingSystem.config.DBConnection;

public class DiscountRepositoryImpl implements DiscountRepository {

    @Override
    public List<Discount> findAll() {

        List<Discount> list = new ArrayList<>();

        String sql = "SELECT * FROM discount";

        try (Connection con = DBConnection.connect();
             Statement st = con.createStatement()) {

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (Exception e) {
            throw new RuntimeException("Error fetching discounts", e);
        }

        return list;
    }

    @Override
    public List<Discount> findActiveDiscounts() {

        List<Discount> list = new ArrayList<>();

        String sql = "SELECT * FROM discount WHERE is_active = true";

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Discount d = new Discount(
                        rs.getInt("discount_id"),
                        rs.getString("discount_name"),
                        DiscountType.valueOf(rs.getString("discount_type")),
                        rs.getDouble("discount_value"),
                        rs.getDouble("min_order_amount"),
                        rs.getDate("valid_from") != null ?
                                rs.getDate("valid_from").toLocalDate() : null,
                        rs.getDate("valid_to") != null ?
                                rs.getDate("valid_to").toLocalDate() : null,
                        rs.getBoolean("is_active")
                );

                list.add(d);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return list;
    }

    @Override
    public void save(Discount d) {

        String sql = """
        INSERT INTO discount
        (discount_name, discount_type, discount_value,
         min_order_amount, valid_from, valid_to, is_active)
        VALUES (?, ?, ?, ?, ?, ?, ?)
    """;

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, d.getName());
            ps.setString(2, d.getType().name());
            ps.setDouble(3, d.getValue());
            ps.setObject(4, d.getMinOrderAmount());
            ps.setObject(5, d.getValidFrom());
            ps.setObject(6, d.getValidTo());
            ps.setBoolean(7, true);

            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Error saving discount", e);
        }
    }

    @Override
    public List<Discount> findApplicableDiscounts(double amount, LocalDate date) {

        List<Discount> list = new ArrayList<>();

        String sql = """
        SELECT * FROM discount
        WHERE is_active = true
        AND (min_order_amount IS NULL OR min_order_amount <= ?)
        AND (valid_from IS NULL OR valid_from <= ?)
        AND (valid_to IS NULL OR valid_to >= ?)
    """;

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setDate(2, Date.valueOf(date));
            ps.setDate(3, Date.valueOf(date));

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (Exception e) {
            throw new RuntimeException("Error fetching discounts", e);
        }

        return list;
    }

    @Override
    public void updateStatus(int discountId, boolean active) {

        String sql = "UPDATE discount SET is_active = ? WHERE discount_id = ?";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBoolean(1, active);
            ps.setInt(2, discountId);

            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Error updating discount status", e);
        }
    }


    private Discount mapRow(ResultSet rs) throws SQLException {

        Discount d = new Discount();

        d.setId(rs.getInt("discount_id"));
        d.setName(rs.getString("discount_name"));
        d.setType(DiscountType.valueOf(rs.getString("discount_type")));
        d.setValue(rs.getDouble("discount_value"));

        d.setMinOrderAmount( rs.getDouble("min_order_amount"));

        Date from = rs.getDate("valid_from");
        if (from != null) d.setValidFrom(from.toLocalDate());

        Date to = rs.getDate("valid_to");
        if (to != null) d.setValidTo(to.toLocalDate());

        d.setActive(rs.getBoolean("is_active"));

        return d;
    }
}
