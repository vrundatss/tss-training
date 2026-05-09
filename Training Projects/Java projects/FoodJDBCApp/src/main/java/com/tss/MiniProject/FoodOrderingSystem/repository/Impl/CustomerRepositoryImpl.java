package com.tss.MiniProject.FoodOrderingSystem.repository.Impl;

import com.tss.MiniProject.FoodOrderingSystem.config.DBConnection;
import com.tss.MiniProject.FoodOrderingSystem.exceptions.EmailAlreadyExistsException;
import com.tss.MiniProject.FoodOrderingSystem.exceptions.PhoneNumberAlreadyExistsException;
import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
import com.tss.MiniProject.FoodOrderingSystem.repository.CustomerRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerRepositoryImpl implements CustomerRepository {

//    @Override
//    public List<Customer> findAllCustomers() {
//        List<Customer> students = new ArrayList();
//
//        try {
//
//            String query = "select * from customer";
//
//            Statement statement = DBConnection.connect().createStatement();
//
//            ResultSet resultSet = statement.executeQuery(query);
//
//            while (resultSet.next()) {
//
//
//               int customerId = resultSet.getInt("customer_id");
//               String name = resultSet.getString("name");
//               String username=  resultSet.getString("username");
//               String  password =  resultSet.getString("password");
//               String email =  resultSet.getString("email");
//               String phone=  resultSet.getString("phone_number");
//
//                System.out.println();
//            }
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e.getMessage());
//        }
//
//        return students;
//    }

    @Override
    public int saveCustomer(Customer customer) throws EmailAlreadyExistsException , PhoneNumberAlreadyExistsException {

        String sql = "INSERT INTO customer(name, username, password, email, phone_number) "
                + "VALUES (?, ?, ?, ?, ?) RETURNING customer_id";

        int customerId = -1;

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, customer.getName());
            ps.setString(2, customer.getUsername());
            ps.setString(3, customer.getPassword());
            ps.setString(4, customer.getEmail());
            ps.setString(5, customer.getPhoneNumber());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                customerId = rs.getInt("customer_id");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return customerId;
    }

    @Override
    public Customer findById(String id) {

        String sql = "SELECT * FROM customer WHERE customer_id = ?";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(id));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Customer customer = new Customer(rs.getString("name"), rs.getString("username"), rs.getString("password"), rs.getString("email"), rs.getString("phone_number"));

                customer.setId(String.valueOf(rs.getInt("customer_id")));
                customer.setName(rs.getString("name"));
                customer.setUsername(rs.getString("username"));
                customer.setPassword(rs.getString("password"));
                customer.setEmail(rs.getString("email"));
                customer.setPhoneNumber(rs.getString("phone_number"));
//                 customer.setAddress(rs.getString("address"));
//                 customer.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

                return customer;
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error while fetching customer by ID : ", e);
        }

        return null;
    }


}
