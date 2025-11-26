package com.itc.bookingservice.exception;

public class InsufficientBalanceException extends Exception{
	public InsufficientBalanceException(String s)
	{
		super(s);
	}
}
