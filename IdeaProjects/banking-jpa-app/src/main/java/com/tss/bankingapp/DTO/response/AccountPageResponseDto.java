package com.tss.bankingapp.DTO.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountPageResponseDto {
    private List<AccountResponseDto> content;
    private int noOfElements;
    private long totalElements;
    private int totalPages;
    private boolean isFirst;
    private boolean isLast;
}
