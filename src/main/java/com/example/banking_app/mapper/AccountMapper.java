package com.example.banking_app.mapper;

import com.example.banking_app.dto.AccountDto;
import com.example.banking_app.entity.Account;

public class AccountMapper {
 public static Account mapToAccount(AccountDto accountdto) {
	Account account=new Account();
	if (accountdto.getId() != null) {
        account.setId(accountdto.getId());
    }
	account.setAccountname(accountdto.getAcountName());
	account.setBalence(accountdto.getBalence());   
	return account;
 }
 
 public static AccountDto mapToAccountDto(Account account) {
		AccountDto accountdto=new AccountDto();
		accountdto.setId(account.getId());
		accountdto.setAcountName(account.getAccountname());
		accountdto.setBalence(account.getBalence());   
		return accountdto;
	 }
}
