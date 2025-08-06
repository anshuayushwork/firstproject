package com.wipro.exception;

public class UserNotFoundException extends Exception {
	public UserNotFoundException() {
		super();
		System.out.println("UNF constr...");

	}

	public UserNotFoundException(String message) {
		super(message);
		System.out.println(message);
	}

	@Override
	public String toString() {
		return "UserNotFoundException toString()";
	}
}
