package com.tss.bankingapp.service;

import com.tss.bankingapp.DTO.request.AccountRequestDto;
import com.tss.bankingapp.DTO.response.AccountResponseDto;
import com.tss.bankingapp.entity.Account;
import com.tss.bankingapp.mapper.AccountMapper;
import com.tss.bankingapp.repository.AccountRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.mapstruct.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.*;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements  AccountService{
    private final AccountRepository accountRepository;

    private final AccountMapper accountMapper;

//    public AccountServiceImpl(AccountRepository accountRepository,
//                              AccountMapper accountMapper) {
//        this.accountRepository = accountRepository;
//        this.accountMapper = accountMapper;
//    }

    //    BankCode + BranchCode + Sequence
    private Long generateAccountNumber() {

        Long maxAccountNumber = accountRepository.findMaxAccountNumber();

        if (maxAccountNumber == null) {
            return 5020000001L;
        }

        return maxAccountNumber + 1;
    }

    public AccountResponseDto createAccount(AccountRequestDto accountRequestDto) {

        Account account = accountMapper.toEntity(accountRequestDto);

        account.setAccountNumber(generateAccountNumber());
        account.setCreationDate(LocalDate.now());

//        Long accountNumber = generateAccountNumber();
//
//        Account account = Account.builder()
//                .accountNumber(accountNumber)
//                .holderName(accountRequestDto.getHolderName())
//                .balance(accountRequestDto.getBalance())
//                .email(accountRequestDto.getEmail())
//                .mobileNo(accountRequestDto.getMobileNo())
//                .creationDate(LocalDate.now())
//                .build();

        Account savedAccount = accountRepository.save(account);

        return accountMapper.toResponseDto(savedAccount);
    }

}
