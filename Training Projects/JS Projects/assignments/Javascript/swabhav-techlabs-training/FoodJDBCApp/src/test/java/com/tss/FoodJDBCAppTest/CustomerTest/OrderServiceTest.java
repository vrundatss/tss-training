package com.tss.FoodJDBCAppTest.CustomerTest;

import com.tss.MiniProject.FoodOrderingSystem.model.order.OrderItem;
import com.tss.MiniProject.FoodOrderingSystem.model.order.OrderStatus;
import com.tss.MiniProject.FoodOrderingSystem.repository.*;
import com.tss.MiniProject.FoodOrderingSystem.service.CustomerService;
import com.tss.MiniProject.FoodOrderingSystem.service.NotificationService;
import com.tss.MiniProject.FoodOrderingSystem.service.OrderService;
import org.junit.jupiter.api.*;
import org.mockito.*;

import java.util.*;
import java.util.List;
import java.util.Scanner;
import java.time.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    @Mock private OrderRepository repo;
    @Mock
    private OrderItemRepository orderItemRepo;
    @Mock
    private DeliveryAgentRepository agentRepo;
    @Mock
    private CustomerRepository customerRepo;
    @Mock
    private FoodItemRepository foodItemRepository;
    @Mock
    private CartRepository cartRepository;
    @Mock
    private CartItemRepository cartItemRepository;

    @Mock
    private OrderService service;
    @Mock
    private NotificationService notificationService;

    @Mock
    private CustomerService customerService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        service = new OrderService(repo , orderItemRepo,
                 agentRepo,
                 customerRepo ,
                 foodItemRepository,
                 cartRepository,
                 cartItemRepository);
    }

//    @Test
//    void testCreateOrder_Success() {
//
//        List<OrderItem> items = new ArrayList<>();
//        items.add(new OrderItem(1, "101", 2, 200.0)); // adjust constructor if needed
//
//        Order order = new Order();
//
//        when(repo.save((com.tss.MiniProject.FoodOrderingSystem.model.order.Order) any(Order.class))).thenReturn(String.valueOf(order));
//
//        Order result = service.createOrder(order);
//
//        assertNotNull(result);
//        assertEquals("ORD-1", result.getOrderId());
//        assertEquals("101", result.getCustomerId());
//        assertEquals(400.0, result.getFinalAmount());
//    }

    @Test
    void testCreateOrder_Failure() {
        when(repo.save(any())).thenThrow(new RuntimeException("DB Error"));

        assertThrows(RuntimeException.class,
                () -> service.createOrderFromCart(String.valueOf(101), 6 , 1000));
    }

    @Test
    void testGetItemsMap() {

        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(1, 2, 100.0));

        when(orderItemRepo.findByOrderId(1)).thenReturn(items);

        Map<Integer, Integer> result = service.getItemIdQty(1);

        assertEquals(1, result.size());
        assertEquals(2, result.get(1)); // itemId to qty
    }
}