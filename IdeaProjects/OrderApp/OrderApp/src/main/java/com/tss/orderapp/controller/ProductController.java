package com.tss.orderapp.controller;

import com.tss.orderapp.dto.request.ProductRequestDto;
import com.tss.orderapp.dto.response.ProductResponseDto;
import com.tss.orderapp.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @PostMapping
    public ResponseEntity<ProductResponseDto> create(@Valid @RequestBody ProductRequestDto dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ProductResponseDto> getById(@PathVariable Long productId) {
        return ResponseEntity.ok(service.getById(productId));
    }

    @PutMapping("/{productId}")
    public ResponseEntity<ProductResponseDto> update(
            @PathVariable Long productId,
            @Valid @RequestBody ProductRequestDto dto) {
        return ResponseEntity.ok(service.update(productId, dto));
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<String> delete(@PathVariable Long productId) {
        service.delete(productId);
        return ResponseEntity.ok("Product deleted successfully..");
    }
}