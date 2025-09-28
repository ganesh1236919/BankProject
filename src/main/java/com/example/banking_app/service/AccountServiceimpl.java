package com.example.banking_app.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.banking_app.dto.AccountDto;
import com.example.banking_app.entity.Account;
import com.example.banking_app.entity.TransactionHistory;
import com.example.banking_app.exceptions.InsufficientBalanceException;
import com.example.banking_app.exceptions.ResourceNotFoundException;
import com.example.banking_app.mapper.AccountMapper;
import com.example.banking_app.repo.AccountRepo;
import com.example.banking_app.repo.TransactionHistoryRepository;
@Service
public class AccountServiceimpl implements AccountService  {

	@Autowired  
	private  AccountRepo accountrepo;
	@Autowired
	private TransactionHistoryRepository historyRepository;
	
//	public  AccountServiceimpl(AccountRepo accountrepo) {
//		this.accountrepo=accountrepo;
//		
//		
//	}
	@Override
	public AccountDto createAccont(AccountDto accountdto) {

		Account accounts =AccountMapper.mapToAccount(accountdto);
		Account accountsaved=accountrepo.save(accounts);
		return AccountMapper.mapToAccountDto(accountsaved);
	}
	
	
	@Override
	public AccountDto getAccountById(Long id) {
		// TODO Auto-generated method stub
		
		
		//Account account=accountrepo.findById(id).orElseThrow(()->new RuntimeException("Account Does no Exit!"));
		
		  Account account = accountrepo.findById(id)
		            .orElseThrow(() -> new ResourceNotFoundException("Account not found for ID: " + id));
		return AccountMapper.mapToAccountDto(account);
	}
	@Override
	public AccountDto deposite(Long id, double amount) {
		// TODO Auto-generated method stub
		Account account = accountrepo.findById(id)
	            .orElseThrow(() -> new ResourceNotFoundException("Account not found for ID: " + id));
		//Account account=accountrepo.findById(id)
				//.orElseThrow(()->new RuntimeException("Account Does no Exit!"));

		double total=account.getBalence()+amount;
		account.setBalence(total);
		Account accountsaved=accountrepo.save(account);
		
		
		 TransactionHistory history = new TransactionHistory();
		    history.setAccount(account);
		    history.setAmount(amount);
		    history.setType("DEPOSIT");
		    history.setRemark("Deposited: " + amount);
		    history.setTimestamp(LocalDateTime.now());

		    historyRepository.save(history);
		
		return AccountMapper.mapToAccountDto(accountsaved);
	}
	@Override
	public AccountDto withdraw(Long id, double amount) {
		// TODO Auto-generated method stub
		
		Account account=accountrepo.findById(id)
				.orElseThrow(()->new ResourceNotFoundException("Account not found for ID: " + id));
		
		 if (account.getBalence() < amount) {
		        throw new InsufficientBalanceException("Insufficient balance to withdraw " + amount);
		    }
		
		
//		if(account.getBalence()<amount) {
//			throw new RuntimeException("insufficient Balence");
//			
//		}
		double total=account.getBalence()-amount;

		 account.setBalence(total);
		 
		 Account savedaccount=accountrepo.save(account);
		 
		 TransactionHistory history = new TransactionHistory();
		    history.setAccount(account);
		    history.setAmount(amount);
		    history.setType("WITHDRAW");
		    history.setRemark("Withdrawn: " + amount);
		    history.setTimestamp(LocalDateTime.now());

		    historyRepository.save(history);

		 
		return AccountMapper.mapToAccountDto(savedaccount);
	}
	@Override
	public List<AccountDto> getAllAccounts() {
		// TODO Auto-generated method stub
		
		List<Account> accounts= accountrepo.findAll();
		
		
		return accounts.stream().map((account)->AccountMapper
				.mapToAccountDto(account)).
				collect(Collectors.toList());
	}
	@Override
	public void deleteAccount(Long id) {

		//Account account=accountrepo.findById(id)
			//	.orElseThrow(()->new RuntimeException("Account Does no Exit!"));
		if (!accountrepo.existsById(id)) {
            throw new ResourceNotFoundException("Account not found for ID: " + id);
        }
		accountrepo.deleteById(id);
		
	}

}
