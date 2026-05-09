package com.tss.bankingapp.DTO.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Data
public class AccountRequestDto {

    @NotNull
    @NotBlank
    private String holderName;
    @NotNull
    @Positive
    private Double balance;
    @Email
    @NotNull
    private  String email;
    @NotNull
    private  Long mobileNo;

}
