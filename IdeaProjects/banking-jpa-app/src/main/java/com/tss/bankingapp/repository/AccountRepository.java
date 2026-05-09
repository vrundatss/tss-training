package com.tss.bankingapp.repository;

import com.tss.bankingapp.DTO.response.AccountResponseDto;
import com.tss.bankingapp.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.*;

public interface AccountRepository extends JpaRepository<Account , Integer> {
//    @Query("SELECT MAX(a.accountNumber) FROM Account a")
//    Long findMaxAccountNumber();

    @Query(value = "SELECT nextval('account_number_seq')", nativeQuery = true)
    Long getNextAccountSequence();

    Optional<Account> findByAccountNumber(Long accountNumber);

    void  deleteByAccountNumber(Long accountNumber);
}
