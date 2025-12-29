package com.java.bankapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.java.bankapp.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
}
