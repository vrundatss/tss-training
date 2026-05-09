package com.tss.bankingapp.controller;

import com.tss.bankingapp.DTO.request.*;
import com.tss.bankingapp.DTO.response.AccountPageResponseDto;
import com.tss.bankingapp.DTO.response.AccountResponseDto;
import com.tss.bankingapp.exception.AccountException;
import com.tss.bankingapp.exception.ErrorResponse;
import com.tss.bankingapp.exception.ResourceNotFoundException;
import com.tss.bankingapp.service.AccountService;
import com.tss.bankingapp.service.AccountServiceImpl;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import  java.util.Map;

@RestController
@RequestMapping("/bankingapp")
@CrossOrigin(origins = "http://localhost:4200/")
public class AccountController {
    private AccountService accountService;

    private static final Logger logger  = LoggerFactory.getLogger(AccountController.class);

    @Autowired
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/accounts")
    public ResponseEntity<?> fetchAllAccounts(
            @RequestParam(required = false) Long accountNumber,
            @RequestParam(defaultValue = "5") int pageSize,
            @RequestParam(defaultValue = "0") int pageNumber) throws ResourceNotFoundException {

        if (accountNumber != null) {
            return ResponseEntity.ok(accountService.fetchAccountByNumber(accountNumber));
        }

        return ResponseEntity.ok(accountService.fetchAllAccounts(pageSize, pageNumber));
    }

    @PostMapping("/accounts/add")
    public ResponseEntity<AccountResponseDto> addNewAccount(@Valid @RequestBody AccountRequestDto accountRequestDto){

        logger.info("Account added..." );
        return ResponseEntity.ok(accountService.createAccount(accountRequestDto));
    }

    @DeleteMapping("/accounts/delete/{accountNumber}")
    public ResponseEntity<String> deleteAccountByNumber(@Valid @PathVariable Long accountNumber) throws ResourceNotFoundException {

        logger.info("Account deleted with account Number : "+ accountNumber );

        accountService.deleteAccount(accountNumber);

        return ResponseEntity.ok("Account deleted successfully...");

//        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/accounts/update/{accountNumber}")
    public ResponseEntity<AccountResponseDto> UpdateAccountByNumber(
            @PathVariable Long accountNumber,
            @RequestBody Map<String, Object> updates) throws AccountException {
        logger.info("Account updated with account Number : "+ accountNumber );

        return ResponseEntity.ok(accountService.partialUpdateAccount(accountNumber, updates));
    }

//    @PatchMapping("/accounts/update/{accountNumber}")
//    public ResponseEntity<AccountResponseDto> partialUpdateAccount(
//            @PathVariable Long accountNumber,
//            @RequestBody AccountPatchDto patchDto) {
//
//        return ResponseEntity.ok(
//                accountService.partialUpdateAccount(accountNumber, patchDto)
//        );
//    }

    //    @PatchMapping("/accounts/{accountNumber}/deposit")
    @PatchMapping("/accounts/deposit")
    public ResponseEntity<AccountResponseDto> DepositAccountByNumber(@Valid @RequestBody DepositRequestDto depositRequestDto) throws ResourceNotFoundException {

        logger.info(depositRequestDto.getAmount() +  " Amount deposited to account number : " + depositRequestDto.getAccountNumber() );
            return ResponseEntity.ok(accountService.deposit(depositRequestDto));
    }

    @PatchMapping("/accounts/{accountNumber}/withdraw")
    public ResponseEntity<AccountResponseDto> WithdrawAccountByNumber(
            @PathVariable Long accountNumber,
            @Valid @RequestBody WithdrawRequestDto withdrawRequestDto) throws ResourceNotFoundException {

        logger.info(withdrawRequestDto.getAmount() +  " Amount deposited to account number : " + accountNumber );

        return ResponseEntity.ok(accountService.withdraw( accountNumber , withdrawRequestDto));
    }

    @PatchMapping("/accounts/transfer")
    public ResponseEntity<String> transferAmount(
            @Valid @RequestBody TransferRequestDto transferRequestDto) throws ResourceNotFoundException, MethodArgumentNotValidException {

        logger.info( " Amount transfered..."  );
//        accountService.transfer(transferRequestDto);
        return ResponseEntity.ok( accountService.transfer(transferRequestDto));

    }

//    @ExceptionHandler
//    public ResponseEntity<ErrorResponse> handleException(AccountException accountException , HttpServletRequest request){
//        ErrorResponse errorResponse = new ErrorResponse();
//        errorResponse.setError(accountException.getMessage());
//        errorResponse.setPath(request.getRequestURI());
//        errorResponse.setMessage(accountException.getMessage());
//        errorResponse.setTimestamp(Instant.now());
//        errorResponse.setStatus(HttpStatus.NOT_FOUND.value());
//
//        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
//    }
}
