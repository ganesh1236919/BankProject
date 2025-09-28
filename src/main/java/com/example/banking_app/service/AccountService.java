package com.example.banking_app.service;

import java.util.List;

import com.example.banking_app.dto.AccountDto;
import com.example.banking_app.entity.Account;

public interface AccountService {
AccountDto createAccont(AccountDto account) ;
AccountDto getAccountById(Long id);
AccountDto deposite(Long id,double amount);

AccountDto withdraw(Long id,double amount);
List<AccountDto> getAllAccounts();
 void deleteAccount(Long id);
}
