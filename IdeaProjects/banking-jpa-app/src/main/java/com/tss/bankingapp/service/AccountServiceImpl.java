package com.tss.bankingapp.service;

import com.tss.bankingapp.DTO.request.*;
import com.tss.bankingapp.DTO.response.AccountPageResponseDto;
import com.tss.bankingapp.DTO.response.AccountResponseDto;
import com.tss.bankingapp.entity.Account;
import com.tss.bankingapp.exception.AccountException;
import com.tss.bankingapp.exception.ResourceNotFoundException;
import com.tss.bankingapp.mapper.AccountMapper;
import com.tss.bankingapp.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.NoSuchElementException;
import org.slf4j.*;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class AccountServiceImpl implements AccountService{

    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;

    private final PaymentFactory paymentFactory;

    private static final Logger logger  = LoggerFactory.getLogger(AccountServiceImpl.class);
    //    BankCode + BranchCode + Sequence
    private Long generateAccountNumber() {

        Long sequence = accountRepository.getNextAccountSequence();

        String bankPrefix = "302";
        String branchPrefix = "602";
        String accountNumber = bankPrefix + branchPrefix + String.format("%05d", sequence);

        return Long.parseLong(accountNumber);
    }

    @Override
    public AccountPageResponseDto fetchAllAccounts(int pageSize, int pageNumber) {
        Pageable pageable = PageRequest.of(pageNumber , pageSize);

        Page<Account> accountPage = accountRepository.findAll(pageable);

        List<AccountResponseDto> accounts =
                accountMapper.toResponseDtoList(accountPage.getContent());

        logger.info( " Fetching all the accounts... "  );

        return new AccountPageResponseDto(
                accounts,
                accountPage.getNumberOfElements(),
                accountPage.getTotalElements(),
                accountPage.getTotalPages(),
                accountPage.isFirst(),
                accountPage.isLast()
        );
    }

    @Override
    public AccountResponseDto createAccount(AccountRequestDto accountRequestDto) {
        Account account = accountMapper.toEntity(accountRequestDto);

        account.setAccountNumber(generateAccountNumber());
        account.setCreationDate(LocalDate.now());

        Account savedAccount = accountRepository.save(account);

        logger.info( " Creating account... "  );

        return accountMapper.toResponseDto(savedAccount);
    }

//    @Override
//    public AccountResponseDto fetchAccountByNumber(Long accountNumber) {
//        return  accountRepository.findByAccountNumber(accountNumber);
//    }
//
        @Override
        public AccountResponseDto fetchAccountByNumber(Long accountNumber) throws ResourceNotFoundException {

            logger.info( " Fetching the account of account number : " + accountNumber  );

            return accountRepository.findByAccountNumber(accountNumber)
                    .map(accountMapper::toResponseDto)
                    .orElseThrow(() -> new ResourceNotFoundException("Account " , accountNumber));
        }

    @Override
//    @Transactional
    public void deleteAccount(Long accountNumber) throws ResourceNotFoundException {

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Account " ,accountNumber));

        logger.info( " deleting accounts of account number :  "+ accountNumber  );

        accountRepository.delete(account);
    }


    @Override
    public AccountResponseDto partialUpdateAccount(Long accountNumber, Map<String, Object> updates) throws ResourceNotFoundException {

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Account " , accountNumber));

        logger.info( " Updating accounts of account number :  "+ accountNumber  );


        updates.forEach((key , value) ->{
            if (key.equals("accountId") || key.equals("accountNumber")) {
                return;
            }
            switch (key){
                case "holderName" -> account.setHolderName((String)value);
                case "balance" -> account.setBalance((Double) value);
                case "email" -> account.setEmail((String)value);
                case "mobileNo" -> account.setMobileNo((Long)value);
            }
        });

//        updates.forEach((key, value) -> {
//
//            Field field = ReflectionUtils.findField(Account.class, key);
//
//            if (field != null) {
//                field.setAccessible(true);
//                ReflectionUtils.setField(field, account, value);
//            }
//
//        });

        return accountMapper.toResponseDto(accountRepository.save(account));
    }

//    public AccountResponseDto partialUpdateAccount(Long accountNumber, AccountPatchDto patchDto) {
//
//        Account account = accountRepository.findByAccountNumber(accountNumber)
//                .orElseThrow(() -> new RuntimeException("Account not found"));
//
//        accountMapper.updateAccountFromDto(patchDto, account);
//
//        Account updatedAccount = accountRepository.save(account);
//
//        return accountMapper.toResponseDto(updatedAccount);
//    }


//    @Override
//    public AccountResponseDto deposit(DepositRequestDto depositRequestDto) throws ResourceNotFoundException {
//        Account account = accountRepository.findByAccountNumber(depositRequestDto.getAccountNumber())
//                .orElseThrow(() -> new ResourceNotFoundException("Account " , depositRequestDto.getAccountNumber()));
//
//        if(depositRequestDto.getAmount() <=0 ){
//            logger.error("error ==> Deposit amount must be greater than zero");
//            throw new RuntimeException("Deposit amount must be greater than zero");
//
//        }
//
//        account.setBalance(account.getBalance() + depositRequestDto.getAmount());
//
//        return accountMapper.toResponseDto(accountRepository.save(account));
//    }

    @Override
    public AccountResponseDto deposit(DepositRequestDto depositRequestDto)
            throws ResourceNotFoundException {

        Account account = accountRepository
                .findByAccountNumber(depositRequestDto.getAccountNumber())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Account",
                        depositRequestDto.getAccountNumber()
                ));

        // Process payment dynamically...
        PaymentService paymentService =
                paymentFactory.getPaymentService(depositRequestDto.getPaymentMethod());

        paymentService.processPayment(depositRequestDto.getAmount());

        account.setBalance(
                account.getBalance() + depositRequestDto.getAmount()
        );

        Account savedAccount = accountRepository.save(account);

        logger.info("Amount {} deposited via {} for account {}",
                depositRequestDto.getAmount(),
                depositRequestDto.getPaymentMethod(),
                depositRequestDto.getAccountNumber()
        );

        return accountMapper.toResponseDto(savedAccount);
    }

    @Override
    public AccountResponseDto withdraw(Long accountNumber, WithdrawRequestDto withdrawRequestDto) throws ResourceNotFoundException {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Account " , accountNumber));

        if(withdrawRequestDto.getAmount() > (account.getBalance() - 500))
        {
            logger.error("error ==> withdraw amount must be greater than zero");
            throw new RuntimeException("Insufficient balance...");
        }

        account.setBalance(account.getBalance() - withdrawRequestDto.getAmount());

        return accountMapper.toResponseDto(accountRepository.save(account));
    }

    @Override
    @Transactional
    public String transfer(TransferRequestDto transferRequestDto) throws ResourceNotFoundException , MethodArgumentNotValidException {
        Account senderAccount = accountRepository.findByAccountNumber(transferRequestDto.getSenderAccountNumber())
                .orElseThrow(() -> new ResourceNotFoundException("Sender Account " , transferRequestDto.getSenderAccountNumber()));

        Account receiverAccount = accountRepository.findByAccountNumber(transferRequestDto.getReceiverAccountNumber())
                .orElseThrow(() -> new ResourceNotFoundException("Receiver Account " , transferRequestDto.getReceiverAccountNumber()));

        Double amount = transferRequestDto.getAmount();

        if(senderAccount.getBalance() < amount)
        {
            logger.error("error ==> Insufficient balance" );
            throw new RuntimeException("Insufficient balance...");
        }

        senderAccount.setBalance(senderAccount.getBalance() - amount);
        receiverAccount.setBalance(receiverAccount.getBalance() + amount);

        accountRepository.save(senderAccount);
        accountRepository.save(receiverAccount);

        return "Transfer successful...";
    }
}
