package com.banking.account_service.controller;

import com.banking.account_service.entity.Account;
import com.banking.account_service.service.AccountService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ui/accounts")
public class AccountUIController {

    private final AccountService accountService;

    public AccountUIController(AccountService accountService) {
        this.accountService = accountService;
    }

    // Show form
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("account", new Account());
        return "account-form"; // account-form.html
    }

    // Handle form submit
    @PostMapping
    public String createAccount(@ModelAttribute Account account, Model model) {
        accountService.saveAccount(account);
        return "redirect:/ui/accounts/list";
    }

    // Show all accounts
    @GetMapping("/list")
    public String listAccounts(Model model) {
        model.addAttribute("accounts", accountService.getAllAccounts());
        return "accounts-list"; // accounts-list.html
    }
}
