package com.tss.MiniProject.FoodOrderingSystem.service;

//import com.tss.MiniProject.FoodOrderingSystem.facade.DeliveryAgentFacade;
import com.tss.MiniProject.FoodOrderingSystem.controller.AppFacade;
import com.tss.MiniProject.FoodOrderingSystem.exceptions.EmailAlreadyExistsException;
import com.tss.MiniProject.FoodOrderingSystem.exceptions.PhoneNumberAlreadyExistsException;
import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
import com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent.DeliveryAgent;
import com.tss.MiniProject.FoodOrderingSystem.model.User.AbstractUser;
import com.tss.MiniProject.FoodOrderingSystem.model.User.UserRole;
import com.tss.MiniProject.FoodOrderingSystem.repository.AuthRepository;
import com.tss.MiniProject.FoodOrderingSystem.repository.CustomerRepository;
import com.tss.MiniProject.FoodOrderingSystem.repository.DeliveryAgentRepository;
import com.tss.MiniProject.FoodOrderingSystem.repository.Impl.AuthRepositoryImpl;
import com.tss.MiniProject.FoodOrderingSystem.repository.Impl.CustomerRepositoryImpl;
import com.tss.MiniProject.FoodOrderingSystem.repository.Impl.DeliveryAgentRepositoryImpl;

public class AuthService {

    private CustomerRepository customerRepo;
    private DeliveryAgentRepository deliveryAgentRepo;
    private AuthRepository authRepo;
    private AppFacade facade;

    public AuthService(AuthRepository authRepository , CustomerRepository customerRepository , DeliveryAgentRepository deliveryAgentRepository) {
        this.customerRepo = customerRepository;
        this.authRepo = authRepository;
        this.deliveryAgentRepo = deliveryAgentRepository;
    }

    public Customer registerCustomer(String name, String username, String email,
                                     String password, String phone) throws PhoneNumberAlreadyExistsException , EmailAlreadyExistsException {

        Customer customer = new Customer(name, username, password, email, phone, null);

        int id = customerRepo.saveCustomer(customer);

        customer.setId(String.valueOf(id));

        return customer;
    }

    public DeliveryAgent registerDeliveryAgent(String name, String username, String password,
                                               String email, String phone , String vehicleNumber) {

        DeliveryAgent deliveryAgent = new DeliveryAgent(name, username, password, email, phone ,vehicleNumber);

        int id = deliveryAgentRepo.saveDeliveryAgent(deliveryAgent);

        deliveryAgent.setId(String.valueOf(id));

        return deliveryAgent;
    }


    public AbstractUser login(UserRole role, String username, String password) {

        AbstractUser user = authRepo
                .findByUsernameAndPassword(role, username, password);

        if (user == null) {
            throw new RuntimeException("Invalid username or password");
        }

        return user;
    }

    public void setFacade(AppFacade facade) {
        this.facade = facade;
    }

//    public Customer login(String username, String password) {
//
//        Customer customer = customerRepo
//                .findByUsernameAndPassword(username, password);
//
//        if (customer == null) {
//            throw new RuntimeException("Invalid username or password....");
//        }
//
//        return customer;
//    }
}