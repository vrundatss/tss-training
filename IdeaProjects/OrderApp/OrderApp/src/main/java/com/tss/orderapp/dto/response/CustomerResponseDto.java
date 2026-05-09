package com.tss.orderapp.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerResponseDto {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private String address;
}
