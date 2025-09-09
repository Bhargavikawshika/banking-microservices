package com.banking.account_service.service;

import java.util.List;
import java.util.Optional;

import com.banking.account_service.entity.Account;

public interface AccountService {
    Account saveAccount(Account account);
    Optional<Account> getAccountById(Long id);
    List<Account> getAllAccounts();
    void deleteAccount(Long id);
    List<Account> getAccountsByCustomerId(Long customerId);
}
