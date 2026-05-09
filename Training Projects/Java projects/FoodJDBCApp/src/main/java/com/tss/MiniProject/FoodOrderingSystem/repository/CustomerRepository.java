package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.exceptions.PhoneNumberAlreadyExistsException;
import com.tss.MiniProject.FoodOrderingSystem.model.Address.Address;
import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;

import java.util.List;

public interface CustomerRepository {

    int saveCustomer(Customer customer) throws PhoneNumberAlreadyExistsException;

    Customer findById(String id);

//    List<Customer> findAllCustomers();

}
