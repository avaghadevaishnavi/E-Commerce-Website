package com.example.hello.exception;

public class AddressNotFoundException extends  RuntimeException{

	public AddressNotFoundException(String message) {
		super(message);
	}
}
