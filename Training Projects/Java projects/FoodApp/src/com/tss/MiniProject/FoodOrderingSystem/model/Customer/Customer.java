package com.tss.MiniProject.FoodOrderingSystem.model.Customer;

import com.tss.MiniProject.FoodOrderingSystem.model.Order.OrderObserver;
import com.tss.MiniProject.FoodOrderingSystem.model.User.AbstractUser;

import java.util.ArrayList;
import java.util.List;

public class Customer extends AbstractUser implements OrderObserver {

    private String phoneNumber;
    private String address;

    private List<String> notifications = new ArrayList<>();

    public Customer() {}

    public Customer(String id, String name, String username, String password,
                    String email, String phoneNumber, String address) {

        super(id, name, username, password , email);

        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String getRole() {
        return "Customer";
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public List<String> getNotifications() {
        return notifications;
    }

    @Override
    public void update(String message) {
        notifications.add(message);
    }

    @Override
    public String toString() {
        return String.format("| %-10s | %-15s | %-12s | %-20s | %-25s | %-10s |",
                getId(),
                getName(),
                getUsername(),
                getEmail() != null ? getEmail() : "N/A",
                getAddress() != null ? getAddress() : "N/A",
                getPhoneNumber());
    }
}