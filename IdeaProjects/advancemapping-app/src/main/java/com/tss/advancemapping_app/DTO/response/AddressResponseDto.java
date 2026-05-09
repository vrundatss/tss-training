package com.tss.advancemapping_app.DTO.response;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AddressResponseDto {

    private Long addressId;
    private String city;
    private String state;
    private Integer pincode;
}