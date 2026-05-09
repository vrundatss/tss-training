package com.tss.bankingapp.DTO.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class AccountPatchDto {
    @NotBlank
    @NotNull
    private String holderName;
    @Positive
    @NotNull
    private Double balance;
    @NotNull
    @Email
    private String email;
    @NotNull
    private Long mobileNo;
}
