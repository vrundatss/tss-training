package com.tss.orderapp.mapper;

import com.tss.orderapp.dto.request.CustomerRequestDto;
import com.tss.orderapp.dto.response.CustomerBasicDto;
import com.tss.orderapp.dto.response.CustomerResponseDto;
import com.tss.orderapp.entity.Customer;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    Customer toEntity(CustomerRequestDto dto);

    CustomerResponseDto toDto(Customer customer);

    List<CustomerResponseDto> toResponseDtoList(List<Customer> customers);


    CustomerBasicDto toBasicDto(Customer customer);
}