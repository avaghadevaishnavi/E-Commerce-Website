package com.example.hello.exception;

public class ItemsNotFoundException extends RuntimeException {
public ItemsNotFoundException(String message) {
	super(message);
}
}