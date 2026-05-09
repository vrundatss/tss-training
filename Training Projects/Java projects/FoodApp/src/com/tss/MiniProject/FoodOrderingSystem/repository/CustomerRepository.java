package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.data.DataStore;
import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;

import java.util.concurrent.ConcurrentMap;

public class CustomerRepository extends GenericBaseRepository<Customer> {

    private final DataStore dataStore = DataStore.getInstance();

    @Override
    protected ConcurrentMap<String, Customer> getStore() {
        return dataStore.getCustomers();
    }

    @Override
    protected String getId(Customer customer) {
        return customer.getId();
    }
}