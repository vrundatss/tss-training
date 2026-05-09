package com.tss.MiniProject.FoodOrderingSystem.model.Customer;

import com.tss.MiniProject.FoodOrderingSystem.model.User.AbstractUser;
import com.tss.MiniProject.FoodOrderingSystem.model.Address.Address;
import com.tss.MiniProject.FoodOrderingSystem.model.order.OrderObserver;

import java.util.ArrayList;
import java.util.List;

public class Customer extends AbstractUser implements OrderObserver {

    private String phoneNumber;
    private Address address;

    private List<String> notifications = new ArrayList<>();

    public Customer(String name, String username, String password, String email, String phoneNumber) {
        super(name, username, password, email);
        this.phoneNumber = phoneNumber;
    }

    public Customer(String name, String username, String password,
                    String email, String phoneNumber, Address address) {

        super(name, username, password, email);
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public Address getAddress() {
        return address;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    @Override
    public void update(String message) {
        notifications.add(message);
    }

    public List<String> getNotifications() {
        return notifications;
    }

    @Override
    public String toString() {
        return String.format("| %-10s | %-15s | %-12s | %-20s | %-10s |",
                id,
                name,
                username,
                email,
                phoneNumber
        );
    }
}