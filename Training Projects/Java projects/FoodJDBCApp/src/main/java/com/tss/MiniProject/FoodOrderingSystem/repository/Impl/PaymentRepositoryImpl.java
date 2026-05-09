package com.tss.MiniProject.FoodOrderingSystem.repository.Impl;

import com.tss.MiniProject.FoodOrderingSystem.config.DBConnection;
import com.tss.MiniProject.FoodOrderingSystem.model.Payment.Payment;
import com.tss.MiniProject.FoodOrderingSystem.model.Payment.PaymentMethod;
import com.tss.MiniProject.FoodOrderingSystem.model.Payment.PaymentStatus;
import com.tss.MiniProject.FoodOrderingSystem.repository.PaymentRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentRepositoryImpl implements PaymentRepository {

    // -------------------- SAVE --------------------
    @Override
    public void save(Payment payment) {

        String sql = """
                INSERT INTO payment
                (order_id, amount, payment_method, payment_status, paid_at, transaction_reference)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, payment.getOrderId());
            ps.setDouble(2, payment.getAmount());
            ps.setString(3, payment.getMethod().name());
            ps.setString(4, payment.getStatus().name());

            if (payment.getPaidAt() != null) {
                ps.setTimestamp(5, Timestamp.valueOf(payment.getPaidAt()));
            } else {
                ps.setNull(5, Types.TIMESTAMP);
            }

            ps.setString(6, payment.getTransaction_reference());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error saving payment", e);
        }
    }

//    // -------------------- FIND BY PAYMENT ID --------------------
//    @Override
//    public Payment findByPaymentId(String paymentId) {
//
//        String sql = "SELECT * FROM payment WHERE payment_id = ?";
//
//        try (Connection con = DBConnection.connect();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setInt(1, Integer.parseInt(paymentId));
//
//            ResultSet rs = ps.executeQuery();
//
//            if (rs.next()) {
//                return mapRow(rs);
//            }
//
//        } catch (Exception e) {
//            throw new RuntimeException("Error finding payment", e);
//        }
//
//        return null;
//    }

    // -------------------- FIND BY ORDER ID --------------------
    @Override
    public Payment findPaymentByOrderId(Integer orderId) {

        String sql = "SELECT * FROM payment WHERE order_id = ?";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapRow(rs);
            }

        } catch (Exception e) {
            throw new RuntimeException("Error finding payment by order", e);
        }

        return null;
    }

//    // -------------------- FIND ALL --------------------
//    @Override
//    public List<Payment> findAll() {
//
//        List<Payment> payments = new ArrayList<>();
//
//        String sql = "SELECT * FROM payment";
//
//        try (Connection con = DBConnection.connect();
//             Statement st = con.createStatement()) {
//
//            ResultSet rs = st.executeQuery(sql);
//
//            while (rs.next()) {
//                payments.add(mapRow(rs));
//            }
//
//        } catch (Exception e) {
//            throw new RuntimeException("Error fetching payments", e);
//        }
//
//        return payments;
//    }

    // -------------------- MAP ROW --------------------
    private Payment mapRow(ResultSet rs) throws SQLException {

        PaymentMethod method =
                PaymentMethod.valueOf(rs.getString("payment_method").toUpperCase());

        Payment payment = new Payment(
                rs.getInt("order_id"),
                method,
                rs.getDouble("amount")
        );

        payment.setPaymentId(String.valueOf(rs.getInt("payment_id")));
        payment.setStatus(PaymentStatus.valueOf(rs.getString("payment_status")));

        Timestamp paidAt = rs.getTimestamp("paid_at");
        if (paidAt != null) {
            payment.setPaidAt(paidAt.toLocalDateTime());
        }

        payment.setTransaction_reference(rs.getString("transaction_reference"));

        return payment;
    }

//    // -------------------- TOTAL SUCCESS PAYMENTS --------------------
//    @Override
//    public double getTotalSuccessfulPayments() {
//
//        String sql = """
//                SELECT COALESCE(SUM(o.final_amount), 0)
//                FROM payment p
//                JOIN orders o ON p.order_id = o.order_id
//                WHERE p.payment_status = 'SUCCESS'
//                """;
//
//        try (Connection conn = DBConnection.connect();
//             PreparedStatement ps = conn.prepareStatement(sql);
//             ResultSet rs = ps.executeQuery()) {
//
//            if (rs.next()) {
//                return rs.getDouble(1);
//            }
//
//        } catch (SQLException e) {
//            throw new RuntimeException("Error calculating total payments", e);
//        }
//
//        return 0;
//    }

    // -------------------- TOTAL SPENT BY CUSTOMER --------------------
    @Override
    public double getTotalSpentByCustomer(String customerId) {

        String sql = """
                SELECT COALESCE(SUM(p.amount), 0)
                FROM payment p
                JOIN orders o ON p.order_id = o.order_id
                WHERE o.customer_id = ? AND p.payment_status = 'SUCCESS'
                """;

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(customerId));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error calculating customer spending", e);
        }

        return 0;
    }
}