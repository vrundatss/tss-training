package com.loanflow.service.impl;

import com.loanflow.entity.Loan;
import com.loanflow.enums.LoanStatus;
import com.loanflow.repository.LoanRepository;
import com.loanflow.service.CacheWarmupService;
import com.loanflow.service.LoanService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CacheWarmupServiceImpl implements CacheWarmupService {
    private final LoanRepository loanRepository;
    private final LoanService loanService;

    // This runs automatically the exact second Tomcat finishes starting up!
    @EventListener(ApplicationReadyEvent.class)
    @Transactional(readOnly = true)
    public void warmUpCache() {
        log.info("Starting Cache Warm-up.....");

        // Fetch all active loans from the DB
        List<Loan> activeLoans = loanRepository.findByStatus(LoanStatus.ACTIVE);

        for (Loan loan : activeLoans) {
            // By calling the @Cacheable method, we force it to load into RAM
            loanService.findByLoanNumber(loan.getLoanNumber());
        }

        log.info("Successfully loaded {} active loans into the In-Memory Cache!", activeLoans.size());
    }
}
