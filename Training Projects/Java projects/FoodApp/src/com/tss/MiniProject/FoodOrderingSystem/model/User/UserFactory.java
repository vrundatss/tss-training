package com.tss.MiniProject.FoodOrderingSystem.model.User;

import com.tss.MiniProject.FoodOrderingSystem.model.Admin.Admin;
import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
import com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent.DeliveryAgent;

import java.util.Map;

public class UserFactory {

    public static AbstractUser createUser(String role, Map<String, String> data) {

        switch (role.toLowerCase()) {

            case "admin":
                Admin admin = new Admin();
                admin.setId(data.get("id"));
                admin.setName(data.get("name"));
                admin.setUsername(data.get("username"));
                admin.setPassword(data.get("password"));
                admin.setEmail(data.get("email"));
                return admin;

            case "customer":
                Customer customer = new Customer();
                customer.setId(data.get("id"));
                customer.setName(data.get("name"));
                customer.setUsername(data.get("username"));
                customer.setPassword(data.get("password"));
                customer.setEmail(data.getOrDefault("email", "unknown@example.com"));
                customer.setAddress(data.getOrDefault("address", "Not Provided"));
                customer.setPhoneNumber(data.getOrDefault("phone", "0"));
                return customer;

            case "deliveryagent":
                DeliveryAgent agent = new DeliveryAgent();
                agent.setId(data.get("id"));
                agent.setName(data.get("name"));
                agent.setUsername(data.get("username"));
                agent.setPassword(data.get("password"));
                agent.setEmail(data.get("email"));
                agent.setVehicleNumber(data.getOrDefault("vehicle", "N/A"));
                agent.setAddress(data.getOrDefault("address", "Unknown"));
                agent.setAvailable(true);
                return agent;

            default:
                throw new IllegalArgumentException("Invalid role: " + role);
        }
    }
}