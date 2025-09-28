package com.example.banking_app.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.banking_app.dto.AccountDto;
import com.example.banking_app.entity.TransactionHistory;
import com.example.banking_app.repo.TransactionHistoryRepository;
import com.example.banking_app.service.AccountService;

@RestController
@RequestMapping("/api/account")
public class AccountController {
	@Autowired
	private AccountService accountservice;
	@Autowired
	private  TransactionHistoryRepository historyRepository;
	
//	public  AccountController(AccountService accountservice,TransactionHistoryRepository historyRepository) {
//		this.accountservice=accountservice;	
//   	this. historyRepository= historyRepository;
//	}

	//addrestapi
	//  to paste the api in postman   http://localhost:8091/api/account
	@PostMapping
	public ResponseEntity<AccountDto>addaccount(@RequestBody AccountDto accountdto){
		
		return new ResponseEntity<>(accountservice.createAccont(accountdto),HttpStatus.CREATED);
	}
	//get account 
	// find account of id  use a  pihttp://localhost:8092/api/account/1  method get  
	@GetMapping("/{id}")
	public ResponseEntity<AccountDto>getAccountById(@PathVariable Long id){
		
		AccountDto  accountdto=accountservice.getAccountById(id);
		
		return ResponseEntity.ok(accountdto);
		
	
	}
	
	// deposite api  	
	// use this url  http://localhost:8070/api/account/3/deposite/99
	 @PutMapping("/{id}/deposite")
     public ResponseEntity<AccountDto>deposite(@PathVariable Long id,@RequestBody  Map <String ,Double>request){
		Double amo=request.get("amount");
	    AccountDto accountdtos=accountservice.deposite(id,amo );		
		return ResponseEntity.ok(accountdtos);	
	 }
	
	// use this api withdraw    http://localhost:8070/api/account/4/deposite
   	 @PutMapping("/{id}/withdraw")
	 public ResponseEntity<AccountDto>withdraw(@PathVariable Long id,@RequestBody  Map <String ,Double>request){
		Double amo=request.get("amount");
	    AccountDto accountdtos=accountservice.withdraw(id,amo );		
		return ResponseEntity.ok(accountdtos);
	}
	
   	 
   	 
   	 // get all restapi   http://localhost:8070/api/account
   	@GetMapping
	public ResponseEntity<List<AccountDto>>getAllAccounts(){
		
		List<AccountDto>  accounts=accountservice.getAllAccounts();
		
		return ResponseEntity.ok(accounts);
		
	
	}
   	@DeleteMapping("/{id}")
public ResponseEntity<String>deletAccount(@PathVariable Long id){
		
		accountservice.deleteAccount(id);
		
		return ResponseEntity.ok("Account Delete Successfully.......");
		
	
	}
   	
   	// show Account transition history  this 
   	//api http://localhost:8073/api/account/1/history
   	@GetMapping("/{id}/history")
   	public ResponseEntity<List<TransactionHistory>> getTransactionHistory(@PathVariable Long id) {
		List<TransactionHistory> history = historyRepository.findByAccountId(id);
   	    return ResponseEntity.ok(history);
   	}	
}
