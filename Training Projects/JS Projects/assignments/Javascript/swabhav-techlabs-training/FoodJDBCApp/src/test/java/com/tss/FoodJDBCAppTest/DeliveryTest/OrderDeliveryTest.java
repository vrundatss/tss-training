package com.tss.FoodJDBCAppTest.DeliveryTest;

import com.tss.MiniProject.FoodOrderingSystem.model.order.Order;
import com.tss.MiniProject.FoodOrderingSystem.model.order.OrderStatus;
import com.tss.MiniProject.FoodOrderingSystem.repository.DeliveryAgentRepository;
import com.tss.MiniProject.FoodOrderingSystem.repository.OrderRepository;
import com.tss.MiniProject.FoodOrderingSystem.repository.Impl.OrderRepositoryImpl;
import com.tss.MiniProject.FoodOrderingSystem.service.CustomerService;
import com.tss.MiniProject.FoodOrderingSystem.service.DeliveryService;

import com.tss.MiniProject.FoodOrderingSystem.service.NotificationService;
import com.tss.MiniProject.FoodOrderingSystem.service.OrderService;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderDeliveryTest {
    @Mock
    private OrderService orderService;
    @Mock
    private CustomerService customerService;
    @Mock
    private NotificationService notificationService;
    @Mock
    private DeliveryAgentRepository deliveryAgentRepository;
    //db
    @Test
    void testFindByAgentIdAndStatus_Success() {
        OrderRepository repo = new OrderRepositoryImpl();

        List<Order> orders = repo.findByAgentIdAndStatus("1", OrderStatus.PENDING);

        assertNotNull(orders);
    }

    @Test
    void testFindByAgentIdAndStatus_NoOrders() {
        OrderRepository repo = new OrderRepositoryImpl();

        List<Order> orders = repo.findByAgentIdAndStatus("9999", OrderStatus.PENDING);

        assertTrue(orders.isEmpty());
    }

    @Test
    void testFindByAgentIdAndStatus_InvalidAgentId() {
        OrderRepository repo = new OrderRepositoryImpl();

        assertThrows(RuntimeException.class, () -> {
            repo.findByAgentIdAndStatus("abc", OrderStatus.PENDING);
        });
    }


    @Test
    void testGetPendingOrdersForAgent_Exception() {

        OrderRepository repo = mock(OrderRepository.class);
        deliveryAgentRepository= mock(DeliveryAgentRepository.class);

        DeliveryService service = new DeliveryService(deliveryAgentRepository , orderService , customerService  ,notificationService);

        when(repo.findByAgentIdAndStatus(any(), any()))
                .thenThrow(new RuntimeException("DB error"));

        assertThrows(RuntimeException.class, () -> {
            service.getAssignedOrders(String.valueOf(1002), OrderStatus.ASSIGNED );
        });
    }

    @Test
    void testAgentIdParsing() {

        String agentId = "1";

        int parsedId = Integer.parseInt(agentId);

        assertEquals(1, parsedId);
    }
}