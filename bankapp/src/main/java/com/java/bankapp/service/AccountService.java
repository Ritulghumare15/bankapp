package com.java.bankapp.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.java.bankapp.entity.Account;
import com.java.bankapp.repository.AccountRepository;

@Service
public class AccountService {

    private final AccountRepository repo;

    public AccountService(AccountRepository repo) {
        this.repo = repo;
    }

    public Account createAccount(Account account) {
        return repo.save(account);
    }

    public List<Account> getAllAccounts() {
        return repo.findAll();
    }
}
