package com.tss.bankingapp.DTO.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class WithdrawRequestDto {

    @NotNull
    @Positive (message = "Withdraw amount must be > 0")
    private Double amount;

    // in future we can add currency , withdrawal method also , so this is extensible and easy to validate
}
