package com.tss.FoodJDBCAppTest.CustomerTest;

import com.tss.MiniProject.FoodOrderingSystem.model.Address.Address;
import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
import com.tss.MiniProject.FoodOrderingSystem.model.User.UserRole;
import com.tss.MiniProject.FoodOrderingSystem.repository.AddressRepository;
import com.tss.MiniProject.FoodOrderingSystem.repository.CustomerRepository;
import com.tss.MiniProject.FoodOrderingSystem.service.CustomerService;
import com.tss.MiniProject.FoodOrderingSystem.service.MenuService;
import com.tss.MiniProject.FoodOrderingSystem.service.OrderService;
import org.junit.jupiter.api.*;
import org.mockito.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class CustomerServiceTest {

    @Mock private CustomerRepository repo;
    @Mock
    private AddressRepository addressRepository;

    @Mock
    private OrderService orderService;
    @Mock
    private MenuService menuService;

    private CustomerService service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        service = new CustomerService(addressRepository , repo,
                orderService , menuService
                );
    }

    @Test
    void testGetCustomerById() {
        when(repo.findById(String.valueOf(1))).thenReturn(new Customer(
                "Vrunda",
                "vrunda_999",
                "vrunda999@gmail.com",
                "Vrunda@999",
                "9999999999"));

        Customer c = service.getCustomerById(String.valueOf(1));

        assertNotNull(c);
    }

    @Test
    void testAddAddress() {
        Address address = new Address();

        service.addAddress(UserRole.CUSTOMER , 1, address);

        verify(addressRepository).addCustomerAddress(1, address);
    }
}