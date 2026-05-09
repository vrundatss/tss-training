package com.tss.MiniProject.FoodOrderingSystem.service;

import com.tss.MiniProject.FoodOrderingSystem.model.Address.Address;
import com.tss.MiniProject.FoodOrderingSystem.repository.AddressRepository;
import com.tss.MiniProject.FoodOrderingSystem.repository.DeliveryAgentRepository;
import com.tss.MiniProject.FoodOrderingSystem.repository.PaymentRepository;

import java.util.List;

public class AddressService {

    private AddressRepository repo;
    public AddressService(AddressRepository repo) {
        this.repo = repo;
    }

    public void addAddress(int customerId, Address address) {
        repo.addCustomerAddress(customerId, address);
    }

    public List<Address> getCustomerAddresses(String customerId) {
        return repo.findByCustomerId(customerId);
    }

    public Address getAddressById(int addressId) {
        return repo.findById(addressId);
    }


}