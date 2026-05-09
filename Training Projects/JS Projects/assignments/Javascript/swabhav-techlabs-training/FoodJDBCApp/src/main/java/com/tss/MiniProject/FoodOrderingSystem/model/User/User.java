package com.tss.MiniProject.FoodOrderingSystem.model.User;

public interface User {
    UserRole getRole();
    String getUsername();
    String getId();
    String getPassword();
}
