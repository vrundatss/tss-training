package com.tss.FoodJDBCAppTest.CustomerTest;


import com.tss.MiniProject.FoodOrderingSystem.model.Payment.Payment;
import com.tss.MiniProject.FoodOrderingSystem.model.Payment.PaymentMethod;
import com.tss.MiniProject.FoodOrderingSystem.repository.OrderRepository;
import com.tss.MiniProject.FoodOrderingSystem.repository.PaymentRepository;
import com.tss.MiniProject.FoodOrderingSystem.service.PaymentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class PaymentServiceTest {
    @Mock
    private PaymentRepository repo;
    private PaymentService service;
    @Mock private OrderRepository orderRepository;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        service = new PaymentService(repo , orderRepository);
    }

    @Test
    void testProcessPayment_Failure() {

        Payment payment = new Payment();

        // to mock exception in void method
        doThrow(new RuntimeException("DB Error"))
                .when(repo)
                .save(any(Payment.class));

        assertThrows(RuntimeException.class,
                () -> service.processPayment(9, payment.getMethod() , 450));
    }

//    @Test
//    void testProcessPayment_Success() {
//
//        Payment payment = new Payment();
//
//        doNothing().when(repo).save(any(Payment.class));
//
//        Payment result = service.processPayment(9, PaymentMethod.COD, 450 );
//
//        assertNotNull(result);
//
//        verify(repo, atLeastOnce()).save(any(Payment.class));
//        verify(orderRepository, atLeastOnce())
//                .updateStatus(Integer.valueOf(anyString()), any());
//    }

}
