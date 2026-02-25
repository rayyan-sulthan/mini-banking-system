package com.rayyan.mini_banking_system.controller;

import com.rayyan.mini_banking_system.dto.AccountRequestDTO;
import com.rayyan.mini_banking_system.entity.Account;
import com.rayyan.mini_banking_system.entity.Transaction;
import com.rayyan.mini_banking_system.service.AccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "Accounts", description = "Operations for account management and transactions")
@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @Operation(summary = "Create a new account", description = "Create a new account with holder name and initial balance")
    @PostMapping
    public ResponseEntity<Account> createAccount(@RequestBody @Valid AccountRequestDTO request) {
        Account account = accountService.createAccount(request.getHolderName(), request.getInitialBalance());
        return ResponseEntity.ok(account);
    }

    @Operation(summary = "Deposit funds", description = "Deposit a specific amount into an account by account number")
    @PostMapping("/{accountNumber}/deposit")
    public ResponseEntity<Account> deposit(@PathVariable String accountNumber,
                                           @RequestParam BigDecimal amount) {
        Account account = accountService.deposit(accountNumber, amount);
        return ResponseEntity.ok(account);
    }

    @Operation(summary = "Withdraw funds", description = "Withdraw a specific amount from an account by account number")
    @PostMapping("/{accountNumber}/withdraw")
    public ResponseEntity<Account> withdraw(@PathVariable String accountNumber,
                                            @RequestParam BigDecimal amount) {
        Account account = accountService.withdraw(accountNumber, amount);
        return ResponseEntity.ok(account);
    }

    @Operation(summary = "Transfer funds", description = "Transfer a specific amount from one account to another")
    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@RequestParam String fromAcc,
                                           @RequestParam String toAcc,
                                           @RequestParam BigDecimal amount) {
        accountService.transfer(fromAcc, toAcc, amount);
        return ResponseEntity.ok("Transfer successful");
    }

    @Operation(summary = "Get transaction history", description = "Retrieve all transactions for a specific account")
    @GetMapping("/{accountNumber}/transactions")
    public ResponseEntity<List<Transaction>> getTransactions(@PathVariable String accountNumber) {
        List<Transaction> transactions = accountService.getTransactions(accountNumber);
        return ResponseEntity.ok(transactions);
    }
}