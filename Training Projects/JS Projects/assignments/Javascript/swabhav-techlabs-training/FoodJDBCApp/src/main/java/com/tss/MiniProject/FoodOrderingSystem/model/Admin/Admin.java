package com.tss.MiniProject.FoodOrderingSystem.model.Admin;

//import com.tss.MiniProject.FoodOrderingSystem.model.Order.OrderObserver;
import com.tss.MiniProject.FoodOrderingSystem.model.User.AbstractUser;
import com.tss.MiniProject.FoodOrderingSystem.model.User.UserRole;
import com.tss.MiniProject.FoodOrderingSystem.model.order.OrderObserver;

import java.util.ArrayList;
import java.util.List;

public class Admin extends AbstractUser implements OrderObserver {

    private String adminLevel;

    private List<String> notifications = new ArrayList<>();

    public Admin(){}

    public Admin( String name, String username, String password,
                 String email) {

        super(  name, username, password , email);

        this.adminLevel = "Owner";
    }

    @Override
    public UserRole getRole() {
        return UserRole.ADMIN;
    }

    public String getAdminLevel() {
        return adminLevel;
    }

    public void setAdminLevel(String adminLevel) {
        this.adminLevel = adminLevel;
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
        return String.format("| %-10s | %-15s | %-12s | %-20s | %-20s | %-10s |",
                getId(),
                name,
                getUsername(),
                email,
                adminLevel,
                getRole());
    }
}