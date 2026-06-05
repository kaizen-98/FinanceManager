package com.mo.financemanager.service;

import com.mo.financemanager.entity.Account;
import com.mo.financemanager.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AccountService {
    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account createAccount(Account account) {
        account.setBalance(BigDecimal.ZERO);
        return accountRepository.save(account);
    }
    public Account getAccountById(Long id) {
        return accountRepository.findById(id).orElse(null);
    }
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

}
