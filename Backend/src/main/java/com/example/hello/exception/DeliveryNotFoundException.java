package com.example.hello.exception;

public class DeliveryNotFoundException extends RuntimeException {

	public DeliveryNotFoundException(String message) {
		super(message);
	}
}
