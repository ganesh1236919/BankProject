 package com.example.banking_app.dto;
public class AccountDto {
 private Long id;
 private String acountName;
 private double balence;
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getAcountName() {
	return acountName;
}
public void setAcountName(String acountName) {
	this.acountName = acountName;
}
public double getBalence() {
	return balence;
}
public void setBalence(double balence) {
	this.balence = balence;
}
public AccountDto() {
	super();
	// TODO Auto-generated constructor stub
}
 
    
 
}
