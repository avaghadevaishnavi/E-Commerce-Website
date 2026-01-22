package com.example.hello.exception;

public class SectionNotFoundException extends RuntimeException {

	public SectionNotFoundException(String message) {
		super(message);
	}
}
