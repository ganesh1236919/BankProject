package com.example.banking_app.exceptions;

public class InsufficientBalanceException  extends RuntimeException{
	public InsufficientBalanceException(String message) {
        super(message);
    }
}
