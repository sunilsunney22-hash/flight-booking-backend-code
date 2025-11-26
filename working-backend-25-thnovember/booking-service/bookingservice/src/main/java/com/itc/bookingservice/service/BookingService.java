package com.itc.bookingservice.service;

import java.math.BigDecimal;

import java.util.List;
import java.util.Optional;

import com.itc.bookingservice.exception.IdNotFoundException;
import com.itc.bookingservice.exception.InsufficientBalanceException;
import com.itc.bookingservice.model.Booking;

public interface BookingService {

	Booking createBooking(Long userId, Long cardId, String flightId, double amount)  throws InsufficientBalanceException;


	List<Booking> getBookings();

	Optional<Booking> getBooking(Long userId) throws IdNotFoundException;

}
