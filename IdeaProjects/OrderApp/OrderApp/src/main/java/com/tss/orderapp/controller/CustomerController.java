package com.tss.orderapp.controller;

import com.tss.orderapp.dto.request.CustomerRequestDto;
import com.tss.orderapp.dto.response.CustomerResponseDto;
import com.tss.orderapp.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService service;

    @PostMapping
    public ResponseEntity<CustomerResponseDto> create(@Valid @RequestBody CustomerRequestDto dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    @GetMapping
    public ResponseEntity<List<CustomerResponseDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerResponseDto> getById(@PathVariable Long customerId) {
        return ResponseEntity.ok(service.getById(customerId));
    }

    @PutMapping("/{customerId}")
    public ResponseEntity<CustomerResponseDto> update(
            @PathVariable Long customerId,
            @Valid @RequestBody CustomerRequestDto dto) {
        return ResponseEntity.ok(service.update(customerId, dto));
    }

    @DeleteMapping("/{customerId}")
    public ResponseEntity<String> delete(@PathVariable Long customerId) {
        service.delete(customerId);
        return ResponseEntity.ok("Customer deleted successfully...");
    }
}