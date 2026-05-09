package com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent;

import com.tss.MiniProject.FoodOrderingSystem.model.Order.OrderObserver;
import com.tss.MiniProject.FoodOrderingSystem.model.User.AbstractUser;

import java.util.ArrayList;
import java.util.List;

public class DeliveryAgent extends AbstractUser implements OrderObserver {

    private String phoneNumber;
    private String vehicleNumber;
    private String address;

    private boolean isAvailable = true;

    private double earnings = 0.0;
    private double totalEarnings = 0.0;

    private List<String> notifications = new ArrayList<>();


    public DeliveryAgent() {}

    public DeliveryAgent(String id, String name, String username, String password,
                         String email, String phoneNumber, String address,
                         String vehicleNumber, boolean isAvailable, double earnings) {

        super(id, name, username, password, email);

        this.phoneNumber = phoneNumber;
        this.address = address;
        this.vehicleNumber = vehicleNumber;
        this.isAvailable = isAvailable;
        this.earnings = earnings;
    }

    @Override
    public String getRole() {
        return "Delivery Agent";
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getAddress() {
        return address;
    }

    public double getEarnings() {
        return earnings;
    }

    public double getTotalEarnings() {
        return totalEarnings;
    }

    public List<String> getNotifications() {
        return notifications;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public void setEarnings(double earnings) {
        this.earnings = earnings;
    }

    public void addToTotalEarnings(double amount) {
        this.totalEarnings += amount;
    }

    @Override
    public void update(String message) {
        notifications.add(message);
    }

    @Override
    public String toString() {

        return String.format(
                "| %-10s | %-15s | %-12s | %-25s | %-12s | %-10s | %-10.2f | %-10.2f |",
                id,
                name,
                phoneNumber == null ? "-" : phoneNumber,
                email == null ? "-" : email,
                vehicleNumber == null ? "-" : vehicleNumber,
                (isAvailable ? "Available" : "Busy"),
                earnings,
                totalEarnings
        );
    }
}