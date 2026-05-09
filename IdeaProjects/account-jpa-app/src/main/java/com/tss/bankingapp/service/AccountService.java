package com.tss.bankingapp.service;

import com.tss.bankingapp.DTO.request.AccountRequestDto;
import com.tss.bankingapp.DTO.response.AccountResponseDto;
import com.tss.bankingapp.entity.Account;

public interface AccountService {
    AccountResponseDto createAccount(AccountRequestDto accountRequestDto);
}
