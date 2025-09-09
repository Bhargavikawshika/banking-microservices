package com.banking.account_service.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.banking.account_service.entity.Account;
import com.banking.account_service.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // 1️⃣ Create a new account
    @PostMapping
    public ResponseEntity<Account> createAccount(@RequestBody Account account) {
        System.out.println("Incoming Account Request: " + account);
        return ResponseEntity.ok(accountService.saveAccount(account));
    }

    // 2️⃣ Get account by ID
    @GetMapping("/{id}")
    public ResponseEntity<Optional<Account>> getAccountById(@PathVariable Long id) {
        return ResponseEntity.ok(accountService.getAccountById(id));
    }

    // 3️⃣ Get all accounts or filter by customerId using query param
    @GetMapping
    public ResponseEntity<List<Account>> getAccounts(@RequestParam(required = false) Long customerId) {
        if (customerId != null) {
            return ResponseEntity.ok(accountService.getAccountsByCustomerId(customerId));
        }
        return ResponseEntity.ok(accountService.getAllAccounts());
    }

    // 4️⃣ Get accounts by customerId using path variable (for WebClient path-style)
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Account>> getAccountsByCustomerPath(@PathVariable Long customerId) {
        return ResponseEntity.ok(accountService.getAccountsByCustomerId(customerId));
    }

    // 5️⃣ Delete an account
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long id) {
        accountService.deleteAccount(id);
        return ResponseEntity.ok("Account deleted successfully!");
    }

}


