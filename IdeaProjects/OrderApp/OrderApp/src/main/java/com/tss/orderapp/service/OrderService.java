package com.tss.orderapp.service;

import com.tss.orderapp.dto.request.OrderRequestDto;
import com.tss.orderapp.dto.response.OrderResponseDto;
import com.tss.orderapp.entity.Customer;
import com.tss.orderapp.entity.Order;
import com.tss.orderapp.entity.Product;
import com.tss.orderapp.exception.ResourceNotFoundException;
import com.tss.orderapp.mapper.OrderMapper;
import com.tss.orderapp.repository.CustomerRepository;
import com.tss.orderapp.repository.OrderRepository;
import com.tss.orderapp.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;
import java.time.*;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepo;
    private final CustomerRepository customerRepo;
    private final ProductRepository productRepo;
    private final OrderMapper orderMapper;

    public OrderResponseDto create(OrderRequestDto dto) {

        Customer customer = customerRepo.findById(dto.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id : " , dto.getCustomerId()));

        List<Product> products = productRepo.findAllById(dto.getProductIds());

        if (products.isEmpty()) {
            throw new RuntimeException("Products not found");
        }

        Order order = new Order();
        order.setCustomer(customer);
        order.setProducts(products);
        order.setOrderDate(LocalDateTime.now());

        double total = products.stream()
                .mapToDouble(Product::getPrice)
                .sum();

        order.setTotalAmount(total);

        return orderMapper.toDto(orderRepo.save(order));
    }

    public List<OrderResponseDto> getAll() {
        return orderRepo.findAll()
                .stream()
                .map(orderMapper::toDto)
                .toList();
    }

    public OrderResponseDto getById(Long id) {
        Order order = orderRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id : " , id));
        return orderMapper.toDto(order);
    }

    public OrderResponseDto update(Long id, OrderRequestDto dto) {

        Order order = orderRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id : " , id));

        Customer customer = customerRepo.findById(dto.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id : " , dto.getCustomerId()));

        List<Product> products = productRepo.findAllById(dto.getProductIds());

        order.setCustomer(customer);
        order.setProducts(products);

        double total = products.stream()
                .mapToDouble(Product::getPrice)
                .sum();

        order.setTotalAmount(total);

        return orderMapper.toDto(orderRepo.save(order));
    }

    public void delete(Long id) {
        if (!orderRepo.existsById(id)) {
            throw new ResourceNotFoundException("Order not found with id : " , id);
        }
        orderRepo.deleteById(id);
    }
}