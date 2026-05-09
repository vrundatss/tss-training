package com.tss.bankingapp.DTO.response;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;

@RequiredArgsConstructor
@Data
public class AccountResponseDto {
    private Integer accountId;
    private Long accountNumber;
    private String holderName;
    private Double balance;
    private String email;
    private Long mobileNo;
    private LocalDate creationDate;
}
