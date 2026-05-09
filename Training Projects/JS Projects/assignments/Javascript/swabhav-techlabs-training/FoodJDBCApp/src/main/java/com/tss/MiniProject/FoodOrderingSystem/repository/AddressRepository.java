package com.tss.MiniProject.FoodOrderingSystem.repository;

import com.tss.MiniProject.FoodOrderingSystem.model.Address.Address;
import java.util.*;

public interface AddressRepository {
    List<Address> findByCustomerId(String customerId);

    Address findById(int addressId);

    void addCustomerAddress(int customerId, Address address);

//    void update(Address address);
//
//    void delete(int addressId);
}
