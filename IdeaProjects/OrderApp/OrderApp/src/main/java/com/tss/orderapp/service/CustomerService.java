package com.tss.orderapp.service;

import com.tss.orderapp.dto.request.CustomerRequestDto;
import com.tss.orderapp.dto.response.CustomerResponseDto;
import com.tss.orderapp.entity.Customer;
import com.tss.orderapp.exception.ResourceNotFoundException;
import com.tss.orderapp.mapper.CustomerMapper;
import com.tss.orderapp.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepo;
    private final CustomerMapper customerMapper;

    public CustomerResponseDto create(CustomerRequestDto dto) {
        Customer customer = customerMapper.toEntity(dto);
        return customerMapper.toDto(customerRepo.save(customer));
    }

    public List<CustomerResponseDto> getAll() {
        List<Customer> customers = customerRepo.findAll();
        return customerMapper.toResponseDtoList(customers);
    }

    public CustomerResponseDto getById(Long id) {
        Customer customer = customerRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id : " , id));
        return customerMapper.toDto(customer);
    }

    public CustomerResponseDto update(Long id, CustomerRequestDto dto) {
        Customer customer = customerRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id : " , id));

        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        customer.setPhone(dto.getPhone());
        customer.setAddress(dto.getAddress());

        return customerMapper.toDto(customerRepo.save(customer));
    }

    public void delete(Long id) {
        if (!customerRepo.existsById(id)) {
            throw new ResourceNotFoundException("Customer not found with id : " , id);
        }
        customerRepo.deleteById(id);
    }
}