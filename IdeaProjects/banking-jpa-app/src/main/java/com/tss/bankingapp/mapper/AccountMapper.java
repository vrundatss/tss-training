package com.tss.bankingapp.mapper;


import com.tss.bankingapp.DTO.request.AccountPatchDto;
import com.tss.bankingapp.DTO.request.AccountRequestDto;
import com.tss.bankingapp.DTO.response.AccountResponseDto;
import com.tss.bankingapp.entity.Account;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    Account toEntity(AccountRequestDto accountRequestDto);

    AccountResponseDto toResponseDto(Account account);

    List<AccountResponseDto> toResponseDtoList(List<Account> accounts);

//    void updateAccountFromDto(AccountPatchDto dto, @MappingTarget Account account);

}
