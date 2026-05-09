package com.tss.orderapp.mapper;

import com.tss.orderapp.dto.response.OrderResponseDto;
import com.tss.orderapp.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.*;

@Mapper(componentModel = "spring", uses = {ProductMapper.class, CustomerMapper.class})
public interface OrderMapper {

    @Mapping(source = "customer", target = "customer")
    @Mapping(source = "products", target = "products")
    OrderResponseDto toDto(Order order);

    List<OrderResponseDto> toDtoList(List<Order> orders);
}
