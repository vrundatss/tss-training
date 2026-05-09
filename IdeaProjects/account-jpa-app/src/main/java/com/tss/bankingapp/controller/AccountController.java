package com.tss.bankingapp.controller;

import com.tss.bankingapp.DTO.request.AccountRequestDto;
import com.tss.bankingapp.DTO.response.AccountResponseDto;
import com.tss.bankingapp.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bankingapp")
public class AccountController {
    private AccountService accountService;

    @Autowired
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }


    @PostMapping("/accounts/add")
    public ResponseEntity<AccountResponseDto> addNewAccount(@RequestBody AccountRequestDto accountRequestDto){
        return ResponseEntity.ok(accountService.createAccount(accountRequestDto));
    }
}
