package com.tss.FoodJDBCAppTest.AuthTest;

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
import com.tss.MiniProject.FoodOrderingSystem.service.AuthService;

import com.tss.MiniProject.FoodOrderingSystem.util.PasswordUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthServiceTest {

    private AuthService authService;

    private AuthRepository authRepository;
    private CustomerRepository customerRepository;
    private DeliveryAgentRepository deliveryAgentRepository;

    @BeforeEach
    void setup() {

        // REAL repository objects (connected to DB)
        authRepository = new AuthRepositoryImpl();
        customerRepository = new CustomerRepositoryImpl();
        deliveryAgentRepository = new DeliveryAgentRepositoryImpl();

        authService = new AuthService(
                authRepository,
                customerRepository,
                deliveryAgentRepository
        );
    }

    // CUSTOMER REGISTRATION TEST
    @Test
    void registerCustomer_shouldInsertIntoDatabase() {

        Customer customer = null;
        try {
            customer = authService.registerCustomer(
                    "Vrunda Chavda",
                    "vrunda_222",
                    "vrunda222@gmail.com",
                    "Vrunda@111",
                    "1111111111"
            );
        } catch (PhoneNumberAlreadyExistsException e) {
            throw new RuntimeException(e);
        }

        assertNotNull(customer);
        assertNotNull(customer.getId());
        assertEquals("Vrunda Chavda", customer.getName());
    }

    // CUSTOMER LOGIN SUCCESS
    @Test
    void login_customer_success() {

        AbstractUser user = authService.login(
                UserRole.CUSTOMER,
                "Tulsi_123",
                PasswordUtil.hash("Tulsi@123")
        );

        assertNotNull(user);
        assertEquals("Tulsi_123", user.getUsername());
    }

    // CUSTOMER LOGIN FAILURE
    @Test
    void login_customer_wrongPassword_shouldThrowException() {

        try {
            authService.registerCustomer(
                    "User2",
                    "user2",
                    "user2@gmail.com",
                    "Pass@123",
                    "7777777777"
            );
        } catch (PhoneNumberAlreadyExistsException e) {
            throw new RuntimeException(e);
        }

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> authService.login(UserRole.CUSTOMER, "user2", "Pass@456")
        );

        assertEquals("Invalid username or password", exception.getMessage());
    }

    // DELIVERY AGENT REGISTRATION
    @Test
    void registerDeliveryAgent_shouldInsertIntoDatabase() {

        DeliveryAgent agent = authService.registerDeliveryAgent(
                "Agent1",
                "agentuser",
                "Pass@123",
                "agent123@gmail.com",
                "6666666666",
                "GJ01AB1234"
        );

        assertNotNull(agent);
        assertNotNull(agent.getId());
        assertEquals("Agent1", agent.getName());
    }

    // DELIVERY AGENT LOGIN SUCCESS
    @Test
    void login_deliveryAgent_success() {

        AbstractUser user = authService.login(
                UserRole.DELIVERY_AGENT,
                "agentuser",
                "Pass@123"
        );

        assertNotNull(user);
        assertEquals("agentuser", user.getUsername());
    }

}
