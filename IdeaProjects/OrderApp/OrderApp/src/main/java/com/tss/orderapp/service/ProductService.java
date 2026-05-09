package com.tss.orderapp.service;


import com.tss.orderapp.dto.request.ProductRequestDto;
import com.tss.orderapp.dto.response.ProductResponseDto;
import com.tss.orderapp.entity.Product;
import com.tss.orderapp.exception.ResourceNotFoundException;
import com.tss.orderapp.mapper.ProductMapper;
import com.tss.orderapp.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repo;
    private final ProductMapper mapper;

    public ProductResponseDto create(ProductRequestDto dto) {
        return mapper.toDto(repo.save(mapper.toEntity(dto)));
    }

    public List<ProductResponseDto> getAll() {
        return repo.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public ProductResponseDto getById(Long id) {
        return mapper.toDto(repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id : " , id)));
    }

    public List<ProductResponseDto> getExpensiveProducts(Double price) {
        return repo.findExpensiveProducts(price)
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public ProductResponseDto update(Long id, ProductRequestDto dto) {
        Product product = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with  id : " , id));

        product.setName(dto.getName());
        product.setPrice(dto.getPrice());

        return mapper.toDto(repo.save(product));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
