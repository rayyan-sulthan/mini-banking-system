package com.rayyan.mini_banking_system.service;

import com.rayyan.mini_banking_system.entity.Account;
import com.rayyan.mini_banking_system.entity.Transaction;
import com.rayyan.mini_banking_system.exception.AccountNotFoundException;
import com.rayyan.mini_banking_system.exception.InsufficientBalanceException;
import com.rayyan.mini_banking_system.exception.InvalidAmountException;
import com.rayyan.mini_banking_system.repository.AccountRepository;
import com.rayyan.mini_banking_system.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public AccountService(AccountRepository accountRepository,
                          TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    public Account createAccount(String holderName, BigDecimal initialBalance) {
        Account account = Account.builder()
                .accountHolderName(holderName)
                .accountNumber(generateAccountNumber())
                .balance(initialBalance)
                .createdAt(LocalDateTime.now())
                .build();

        return accountRepository.save(account);
    }

    @Transactional
    public Account deposit(String accountNumber, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Deposit amount must be greater than 0");
        }

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        account.setBalance(account.getBalance().add(amount));

        transactionRepository.save(Transaction.builder()
                .accountNumber(accountNumber)
                .type("DEPOSIT")
                .amount(amount)
                .timestamp(LocalDateTime.now())
                .details("Deposit")
                .build());

        return account;
    }

    @Transactional
    public Account withdraw(String accountNumber, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Withdraw amount must be greater than 0");
        }

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        account.setBalance(account.getBalance().subtract(amount));

        transactionRepository.save(Transaction.builder()
                .accountNumber(accountNumber)
                .type("WITHDRAW")
                .amount(amount)
                .timestamp(LocalDateTime.now())
                .details("Withdrawal")
                .build());

        return account;
    }

    @Transactional
    public void transfer(String fromAcc, String toAcc, BigDecimal amount) {
        if (fromAcc.equals(toAcc)) {
            throw new InvalidAmountException("Cannot transfer to the same account");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Transfer amount must be greater than 0");
        }

        withdraw(fromAcc, amount);
        deposit(toAcc, amount);

        transactionRepository.save(Transaction.builder()
                .accountNumber(fromAcc)
                .type("TRANSFER")
                .amount(amount)
                .timestamp(LocalDateTime.now())
                .details("Transferred to " + toAcc)
                .build());

        transactionRepository.save(Transaction.builder()
                .accountNumber(toAcc)
                .type("TRANSFER")
                .amount(amount)
                .timestamp(LocalDateTime.now())
                .details("Received from " + fromAcc)
                .build());
    }

    public List<Transaction> getTransactions(String accountNumber) {
        accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));
        return transactionRepository.findByAccountNumberOrderByTimestampDesc(accountNumber);
    }

    private String generateAccountNumber() {
        return UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}