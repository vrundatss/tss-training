package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.model.Category.Category;
import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
import com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent.DeliveryAgent;
import java.util.*;

public interface AdminRepository {

    List<DeliveryAgent> findAllAgents();

    List<Customer> findAllCustomers();


    void insertCategory(String category);

    double getTotalRevenue();

    List<String> listOfCategory();
    void loadDefaultCategories();
}