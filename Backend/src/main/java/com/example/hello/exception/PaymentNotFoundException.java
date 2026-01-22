package com.example.hello.exception;

public class PaymentNotFoundException extends RuntimeException{

	
	public PaymentNotFoundException(String message) {
		super(message);
	}
}
