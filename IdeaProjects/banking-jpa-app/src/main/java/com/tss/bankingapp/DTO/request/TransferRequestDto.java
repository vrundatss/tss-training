package com.tss.bankingapp.DTO.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class TransferRequestDto {

    @NotNull
    private Long senderAccountNumber;
    @NotNull
    private Long receiverAccountNumber;
    @NotNull
    @Positive(message =  "amount must be positive ")
    private Double amount;

}
