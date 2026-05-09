package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
import com.tss.MiniProject.FoodOrderingSystem.model.User.AbstractUser;
import com.tss.MiniProject.FoodOrderingSystem.model.User.UserRole;

public interface AuthRepository {
    AbstractUser findByUsernameAndPassword(UserRole role ,String username, String password);
}
