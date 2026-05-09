package com.tss.FoodJDBCAppTest.CartServiceTest;

import com.tss.MiniProject.FoodOrderingSystem.controller.AppFacade;
import com.tss.MiniProject.FoodOrderingSystem.controller.CustomerController;
import com.tss.MiniProject.FoodOrderingSystem.model.cart.CartItem;
import com.tss.MiniProject.FoodOrderingSystem.model.Address.Address;
import com.tss.MiniProject.FoodOrderingSystem.model.order.Order;
import com.tss.MiniProject.FoodOrderingSystem.model.Payment.Payment;
import com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent.DeliveryAgent;
import com.tss.MiniProject.FoodOrderingSystem.model.menu.FoodItem;
import com.tss.MiniProject.FoodOrderingSystem.model.Customer.Customer;
import com.tss.MiniProject.FoodOrderingSystem.service.*;

import org.junit.jupiter.api.*;
import org.mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class CartSubMenuTest {

    @Mock
    private AppFacade facade;

    @Mock
    private CartService cartService;

    @Mock
    private AdminService adminService;

    @Mock
    private AddressService addressService;

    @Mock
    private CustomerService customerService;

    @Mock
    private PaymentService paymentService;

    @Mock
    private OrderService orderService;

    @Mock
    private InvoiceService invoiceService;

    @Mock
    private DiscountService discountService;
    @Mock
    private NotificationService notificationService;

    private Customer currentCustomer;
    private Scanner scanner;

    private CustomerController cartUI;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        // Use class fields, do not declare new local variables!
        facade = mock(AppFacade.class);
        cartService = mock(CartService.class);
        addressService = mock(AddressService.class);
        customerService = mock(CustomerService.class);
        orderService = mock(OrderService.class);
        paymentService = mock(PaymentService.class);
        discountService= mock(DiscountService.class);
        adminService = mock(AdminService.class);
        invoiceService = mock(InvoiceService.class);
        notificationService = mock(NotificationService.class);


        // Setup currentCustomer correctly
        Address addr = new Address();
        addr.setAddress_id(1);
        addr.setFlatNumber("11");
        addr.setArea("101");
        addr.setCity("rjt");
        addr.setPincode("123123");

        currentCustomer = new Customer(
                "Test User ",
                "testuser",
                "password123",
                "test@example.com",
                "9999999999",
                addr
        );
        currentCustomer.setId(String.valueOf(101)); // correct class field assignment

        // Mock facade services
        when(facade.getCartService()).thenReturn(cartService);
        when(facade.getAddressService()).thenReturn(addressService);
        when(facade.getCustomerService()).thenReturn(customerService);
        when(facade.getPaymentService()).thenReturn(paymentService);
        when(facade.getOrderService()).thenReturn(orderService);
        when(facade.getDiscountService()).thenReturn(discountService);
        when(facade.getAdminService()).thenReturn(adminService);
        when(facade.getInvoiceService()).thenReturn(invoiceService);
        doNothing().when(invoiceService)
                .printInvoice(any(Order.class), any(Payment.class), any(DeliveryAgent.class) , anyString() , anyDouble());

        when(discountService.getApplicableDiscounts(anyDouble())).thenReturn(List.of()); // to avoid npe
        when(facade.getNotificationService()).thenReturn(notificationService);

        doNothing().when(notificationService)
                .notifyUser(any(), anyString());

        // MOCK checkout() to return a real Order
        Order order = new Order();
        order.setOrderId(101);
        order.setDeliveryAgentId("201");
        when(customerService.checkout(eq(currentCustomer.getId()), anyInt(), anyDouble()))
                .thenReturn(order);

        // MOCK payment
        when(paymentService.handlePayment(any(), eq(order))).thenReturn(true);
        Payment payment = new Payment();
        when(paymentService.findPaymentByOrderId(order.getOrderId())).thenReturn(payment);

        // MOCK delivery agent
        DeliveryAgent agent = new DeliveryAgent();
        when(facade.getAdminService().getDeliveryAgentById(order.getDeliveryAgentId()))
                .thenReturn(agent);

        // MOCK addresses
        when(addressService.getCustomerAddresses(currentCustomer.getId())).thenReturn(List.of(addr));


        // Setup scanner mock
        scanner = mock(Scanner.class);

        // Assign CustomerController to class field
        cartUI = new CustomerController(facade, scanner);
        cartUI.setCurrentCustomer(currentCustomer);
    }

    @Test
    @DisplayName("Should show empty cart message")
    void testEmptyCart() {
        when(cartService.viewCart(currentCustomer.getId())).thenReturn(List.of());

        cartUI.setCurrentCustomer(currentCustomer);
        cartUI.cartSubMenu();

        verify(cartService).viewCart(currentCustomer.getId());
    }

    @Test
    @DisplayName("Remove item from cart")
    void testRemoveItem() {
        CartItem ci = new CartItem();
        ci.setCartItemId(1);
        ci.setFoodItemId(2);
        ci.setQuantity(3);
        ci.setItem(new FoodItem());

        when(cartService.viewCart(currentCustomer.getId())).thenReturn(List.of(ci));
        when(scanner.nextInt()).thenReturn(3, 2, 0); // 3=Remove, 2=Item ID, 0=Back

        cartUI.setCurrentCustomer(currentCustomer);
        cartUI.cartSubMenu();

        verify(cartService).removeItem(currentCustomer.getId(), 2);
    }

    @Test
    @DisplayName("Clear cart")
    void testClearCart() {
        CartItem ci = new CartItem();
        ci.setCartItemId(1);
        ci.setFoodItemId(2);
        ci.setQuantity(3);
        ci.setItem(new FoodItem());

        when(cartService.viewCart(currentCustomer.getId())).thenReturn(List.of(ci));
        when(scanner.nextInt()).thenReturn(4); // 4 = clear cart

        cartUI.setCurrentCustomer(currentCustomer);
        cartUI.cartSubMenu();

        verify(cartService).clearCart(currentCustomer.getId());
    }
}