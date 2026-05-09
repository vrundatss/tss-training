package com.tss.bankingapp.mapper;


import com.tss.bankingapp.DTO.request.AccountRequestDto;
import com.tss.bankingapp.DTO.response.AccountResponseDto;
import com.tss.bankingapp.entity.Account;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    Account toEntity(AccountRequestDto accountRequestDto);

    AccountResponseDto toResponseDto(Account account);

}
