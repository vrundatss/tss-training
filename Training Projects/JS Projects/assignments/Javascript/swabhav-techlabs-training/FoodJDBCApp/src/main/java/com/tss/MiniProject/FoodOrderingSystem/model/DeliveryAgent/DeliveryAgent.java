package com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent;

//import com.tss.MiniProject.FoodOrderingSystem.model.Order.OrderObserver;
import com.tss.MiniProject.FoodOrderingSystem.model.User.AbstractUser;
import com.tss.MiniProject.FoodOrderingSystem.model.User.UserRole;
import com.tss.MiniProject.FoodOrderingSystem.model.order.OrderObserver;

import java.util.ArrayList;
import java.util.List;

public class DeliveryAgent extends AbstractUser  implements OrderObserver {

    private String phoneNumber;
    private String vehicleNumber;
    private boolean isAvailable = true;

    private double earnings = 0.0;
    private double totalEarnings = 0.0;
    private int deliveryCount;

    private List<String> notifications = new ArrayList<>();


    public DeliveryAgent() {}

    public DeliveryAgent( String name, String username, String password,
                         String email, String phoneNumber , String vehicleNumber) {

        super(name, username, password, email);

        this.phoneNumber = phoneNumber;
        this.vehicleNumber = vehicleNumber;
        this.isAvailable = true;
        this.earnings = 0;
        this.deliveryCount = 0;
    }

    @Override
    public UserRole getRole() {
        return UserRole.DELIVERY_AGENT;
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

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public void setEarnings(double earnings) {
        this.earnings = earnings;
    }

    public void addToTotalEarnings(double amount) {
        this.totalEarnings += amount;
    }

    public int getDeliveryCount() {
        return deliveryCount;
    }

    public void setDeliveryCount(int deliveryCount) {
        this.deliveryCount = deliveryCount;
    }

    @Override
    public void update(String message) {
        notifications.add(message);
    }


    @Override
    public String toString() {

        return String.format("| %-10s | %-15s | %-12s | %-20s | %-15s | %-12s | %-8s | %-10.2f | %-5d |",
                getId(),
                getName(),
                getUsername(),
                getEmail(),
                phoneNumber,
                vehicleNumber,
                isAvailable() ? "YES" : "NO",
                earnings,
                deliveryCount
        );
    }
}