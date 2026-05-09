package com.tss.orderapp.dto.response;

import lombok.Data;
import java.util.List;
import java.time.*;

@Data
public class OrderResponseDto {


    private Long id;
    private LocalDateTime orderDate;
    private Double totalAmount;

    private CustomerBasicDto customer;
    private List<ProductResponseDto> products;

}
