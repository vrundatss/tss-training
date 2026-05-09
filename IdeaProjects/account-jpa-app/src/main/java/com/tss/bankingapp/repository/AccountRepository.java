package com.tss.bankingapp.repository;

import com.tss.bankingapp.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface AccountRepository extends JpaRepository<Account , Integer> {
    @Query("SELECT MAX(a.accountNumber) FROM Account a")
    Long findMaxAccountNumber();

}
