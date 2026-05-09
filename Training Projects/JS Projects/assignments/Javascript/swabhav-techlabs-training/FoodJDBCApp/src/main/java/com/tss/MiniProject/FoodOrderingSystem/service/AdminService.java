package com.tss.MiniProject.FoodOrderingSystem.service;

import com.tss.MiniProject.FoodOrderingSystem.model.Admin.Admin;
import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
import com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent.DeliveryAgent;
import com.tss.MiniProject.FoodOrderingSystem.repository.AdminRepository;
import com.tss.MiniProject.FoodOrderingSystem.repository.DeliveryAgentRepository;
import com.tss.MiniProject.FoodOrderingSystem.repository.PaymentRepository;

import java.util.List;

public class AdminService {

    private final AdminRepository repo;
    private final DeliveryAgentRepository deliveryAgentRepository;
    private final PaymentRepository paymentRepository;

    private Admin currentAdmin;

    public AdminService(AdminRepository repo , DeliveryAgentRepository deliveryAgentRepository,PaymentRepository paymentRepository) {
        this.deliveryAgentRepository = deliveryAgentRepository;
        this.repo = repo;
        this.paymentRepository = paymentRepository;
    }

    public void setAdmin(Admin admin) {
        this.currentAdmin = admin;
    }

    public List<DeliveryAgent> listAllAgents() {
        return repo.findAllAgents();
    }

    public List<Customer> listCustomers() {
        return repo.findAllCustomers();
    }

    public void listCategories() {
        repo.listOfCategory().forEach(System.out::println);
    }

    public void addCategory(String category) {
        repo.insertCategory(category);
    }

    public double getTotalPlatformRevenue() {
        return repo.getTotalRevenue();
    }

    public DeliveryAgent getDeliveryAgentById(String deliveryAgentId) {

        if (deliveryAgentId == null) return null;

        return deliveryAgentRepository.findById(String.valueOf(deliveryAgentId));
    }

    public Admin getAdmin() {
        return currentAdmin;
    }


    public Double getCustomerTotalSpent(String cid) {

        return paymentRepository.getTotalSpentByCustomer(cid);
    }

    public double getTotalAgentPayouts() {

        return deliveryAgentRepository.getTotalEarnings();
    }

    public void loadDefaultCategories(){
        repo.loadDefaultCategories();
    }

}
