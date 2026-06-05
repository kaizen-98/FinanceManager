package com.mo.financemanager.controller;


import com.mo.financemanager.entity.Account;
import com.mo.financemanager.enums.AccountType;
import org.springframework.ui.Model;
import com.mo.financemanager.service.AccountService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@RequestMapping("/accounts")
@Controller
public class AccountController {
    private final AccountService accountService;
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping
    public String getAllAccounts(Model model) {
        model.addAttribute("accounts", accountService.getAllAccounts());
        return "accounts/list";
    }
    @GetMapping("/new")
    public String showCreateForm(Model model) {

        model.addAttribute("account", new Account());
        model.addAttribute("accountTypes", AccountType.values());
        return "accounts/create";
    }
    @PostMapping
    public String createAccount(@ModelAttribute Account account) {
        accountService.createAccount(account);
        return "redirect:/accounts";
    }

}
