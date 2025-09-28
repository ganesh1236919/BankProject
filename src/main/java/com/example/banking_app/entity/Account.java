package com.example.banking_app.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "account")
public class Account {	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
  private String accountname;
  private double balence;
public Account() {
	//super();
	// TODO Auto-generated constructor stub
}
public long getId() {
	return id;
}
public void setId(long id) {
	this.id = id;
}
public String getAccountname() {
	return accountname;
}
public void setAccountname(String accountname) {
	this.accountname = accountname;
}
public double getBalence() {
	return balence;
}
public void setBalence(double balence) {
	this.balence = balence;
}  
}
