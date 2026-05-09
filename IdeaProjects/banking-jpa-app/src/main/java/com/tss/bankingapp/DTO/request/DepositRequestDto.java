package com.tss.bankingapp.DTO.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class DepositRequestDto {

    @NotNull
    private Long accountNumber;
    @NotNull
    @Positive(message = "Amount must be greater than 0")
    private Double amount;
    @NotNull
    private String paymentMethod;

}
