package com.example.hello.exception;

public class CustomerNotFoundException  extends RuntimeException{
public CustomerNotFoundException(String message) {
	super(message);
}
}
