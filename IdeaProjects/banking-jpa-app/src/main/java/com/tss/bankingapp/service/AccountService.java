package com.tss.bankingapp.service;

import com.tss.bankingapp.DTO.request.AccountRequestDto;
import com.tss.bankingapp.DTO.request.DepositRequestDto;
import com.tss.bankingapp.DTO.request.TransferRequestDto;
import com.tss.bankingapp.DTO.request.WithdrawRequestDto;
import com.tss.bankingapp.DTO.response.AccountPageResponseDto;
import com.tss.bankingapp.DTO.response.AccountResponseDto;
import com.tss.bankingapp.entity.Account;
import com.tss.bankingapp.exception.AccountException;
import com.tss.bankingapp.exception.ResourceNotFoundException;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.Optional;
import java.util.Map;

public interface AccountService {
    AccountResponseDto createAccount(AccountRequestDto accountRequestDto);

    AccountPageResponseDto fetchAllAccounts(int pageSize , int pageNumber);

    AccountResponseDto fetchAccountByNumber(Long accountNumber) throws ResourceNotFoundException;

    void deleteAccount(Long accountNumber) throws ResourceNotFoundException;

    AccountResponseDto partialUpdateAccount(Long accountNumber, Map<String, Object> updates) throws ResourceNotFoundException;

//    AccountResponseDto deposit(Long accountNumber, Double amount);

//    AccountResponseDto withdraw(Long accountNumber, Double amount);

//    AccountResponseDto transfer(Long senderAccountNumber, Long receiverAccountNumber, Double amount);

        AccountResponseDto deposit(DepositRequestDto depositRequestDto) throws ResourceNotFoundException;
//
    AccountResponseDto withdraw(Long accountNumber,WithdrawRequestDto withdrawRequestDto) throws ResourceNotFoundException;
//
//    AccountResponseDto transfer(TransferRequestDto transferRequestDto);

    String transfer(TransferRequestDto request) throws ResourceNotFoundException, MethodArgumentNotValidException;

}
