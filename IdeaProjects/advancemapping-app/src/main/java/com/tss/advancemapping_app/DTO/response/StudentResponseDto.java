package com.tss.advancemapping_app.DTO.response;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@NoArgsConstructor
public class StudentResponseDto {


    private Long studentId;
    private Long rollNo;
    private String name;

    private AddressResponseDto address;
}