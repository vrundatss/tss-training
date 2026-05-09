package com.tss.orderapp.mapper;

import com.tss.orderapp.dto.request.ProductRequestDto;
import com.tss.orderapp.dto.response.ProductResponseDto;
import com.tss.orderapp.entity.Product;
import org.mapstruct.Mapper;
import java.util.*;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    Product toEntity(ProductRequestDto dto);

    ProductResponseDto toDto(Product product);

    List<ProductResponseDto> toDtoList(List<Product> products);
}