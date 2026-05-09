//package com.tss.FoodJDBCAppTest.DeliverAgentTest;
//
//import com.tss.MiniProject.FoodOrderingSystem.controller.AppFacade;
//import com.tss.MiniProject.FoodOrderingSystem.controller.DeliveryAgentController;
//import com.tss.MiniProject.FoodOrderingSystem.model.DeliveryAgent.DeliveryAgent;
//import com.tss.MiniProject.FoodOrderingSystem.service.*;
//import org.mockito.Mock;
//import java.util.*;
//
//import org.junit.jupiter.api.*;
//import org.mockito.*;
//
//import static org.junit.jupiter.api.Assertions.assertTrue;
//import static org.mockito.Mockito.*;
//
//import static org.mockito.Mockito.mock;
//import static org.mockito.Mockito.when;
//
//
//class DeliveryAgentTest {
//
//    @Mock
//    private AppFacade facade;
//    @Mock private AuthService authService;
//    @Mock private DeliveryService deliveryService;
//    @Mock private CustomerService customerService;
//    @Mock private OrderService orderService;
//    @Mock private MenuService menuService;
//    @Mock private NotificationService notificationService;
//
//    private DeliveryAgentController controller;
//    private Scanner scanner;
//    private DeliveryAgent agent;
//
//    @BeforeEach
//    void setup() {
//        MockitoAnnotations.openMocks(this);
//
//        scanner = mock(Scanner.class);
//
//        // Mock services
//        when(facade.getAuthService()).thenReturn(authService);
//        when(facade.getDeliveryService()).thenReturn(deliveryService);
//        when(facade.getCustomerService()).thenReturn(customerService);
//        when(facade.getOrderService()).thenReturn(orderService);
//        when(facade.getMenuService()).thenReturn(menuService);
//        when(facade.getNotificationService()).thenReturn(notificationService);
//
//        controller = new DeliveryAgentController(facade, scanner);
//
//        // Setup agent
//        agent = new DeliveryAgent();
//        agent.setId("101");
//        agent.setName("Agent1");
//        agent.setAvailable(true);
//        agent.setEarnings(500);
//    }
//
//    // ================= AUTH =================
//
//    @Test
//    void testLoginSuccess() {
//        when(scanner.nextLine()).thenReturn("");
//        when(scanner.next()).thenReturn("user", "pass");
//        when(authService.login(any(), anyString(), anyString())).thenReturn(agent);
//
//        controller.authMenu();
//
//        verify(notificationService).subscribeAgent(agent);
//    }
//
//    @Test
//    void testLoginFailure() {
//        when(scanner.nextLine()).thenReturn("");
//        when(scanner.next()).thenReturn("user", "wrong");
//        when(authService.login(any(), anyString(), anyString())).thenReturn(null);
//
//        controller.authMenu();
//
//        verify(notificationService, never()).subscribeAgent(any());
//    }
//
//    @Test
//    void testSignup() {
//        when(scanner.nextLine()).thenReturn("");
//        when(scanner.next()).thenReturn("name","user","email","9999999999","vehicle","pass");
//
//        controller.authMenu();
//
//        verify(authService, atLeastOnce()).registerDeliveryAgent(
//                anyString(), anyString(), anyString(),
//                anyString(), anyString(), anyString()
//        );
//    }
//
//    // ================= TASKS =================
//
//    @Test
//    void testNoAssignedOrders() {
//        when(deliveryService.getPendingOrdersForAgent(anyString()))
//                .thenReturn(List.of());
//
//        controller.tasksSubMenu(); // make method public for testing
//
//        verify(deliveryService).getPendingOrdersForAgent(anyString());
//    }
//
//    @Test
//    void testAcceptOrder() {
//        Order order = new Order();
//        order.setOrderId("1");
//        order.setCustomerId("101");
//
//        when(deliveryService.getPendingOrdersForAgent(anyString()))
//                .thenReturn(List.of(order));
//
//        when(scanner.nextInt()).thenReturn(1, 1, 0); // accept + order id + exit
//
//        controller.tasksSubMenu();
//
//        verify(deliveryService).acceptOrder(anyString(), eq("1"));
//    }
//
//    @Test
//    void testMarkDelivered() {
//        Order order = new Order();
//        order.setOrderId("1");
//        order.setCustomerId("101");
//
//        when(deliveryService.getPendingOrdersForAgent(anyString()))
//                .thenReturn(List.of(order));
//
//        when(scanner.nextInt()).thenReturn(2, 1, 0);
//
//        controller.tasksSubMenu();
//
//        verify(deliveryService).markDelivered(anyString(), eq("1"));
//    }
//
//    // ================= WALLET =================
//
//    @Test
//    void testWalletViewHistory() {
//        Order order = new Order();
//        order.setOrderId("1");
//
//        when(scanner.nextInt()).thenReturn(1, 0);
//        when(deliveryService.getDeliveredHistory(anyString()))
//                .thenReturn(List.of(order));
//
//        controller.walletSubMenu();
//
//        verify(deliveryService).getDeliveredHistory(anyString());
//    }
//
//    // ================= TOGGLE =================
//
//    @Test
//    void testToggleAvailability() {
//        controller.toggleAvailability();
//
//        verify(deliveryService)
//                .updateAgentStatus(eq("101"), eq(false));
//    }
//
//    // ================= NOTIFICATIONS =================
//
//    @Test
//    void testEmptyNotifications() {
//        agent.setNotifications(List.of());
//
//        controller.notificationMenu();
//    }
//
//    @Test
//    void testClearNotifications() {
//        agent.setNotifications(new ArrayList<>(List.of("Order Assigned")));
//
//        when(scanner.next()).thenReturn("y");
//
//        controller.notificationMenu();
//
//        assertTrue(agent.getNotifications().isEmpty());
//    }
//}