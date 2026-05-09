package com.tss.bankingapp.DTO.request;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Data
public class AccountRequestDto {

    private String holderName;
    private Double balance;
    private  String email;
    private  Long mobileNo;
}
