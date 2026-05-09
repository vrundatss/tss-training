package com.tss.advancemapping_app.DTO.request;


import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class AddressRequestDto {

    @NonNull
    private String city;

    @NonNull
    private String state;

    @NonNull
    private Integer pincode;
}