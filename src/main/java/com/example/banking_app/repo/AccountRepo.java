package com.example.banking_app.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.banking_app.entity.Account;

public interface AccountRepo extends JpaRepository<Account, Long> {

}
