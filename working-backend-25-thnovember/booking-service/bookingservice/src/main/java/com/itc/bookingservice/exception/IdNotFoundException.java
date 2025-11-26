package com.itc.bookingservice.exception;

public class IdNotFoundException extends RuntimeException {
	public IdNotFoundException(Long id)
	{
		super("Booking not found for userId: "+id);
	}
	

}
