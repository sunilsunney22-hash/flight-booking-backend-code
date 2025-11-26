package com.itc.bookingservice.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.itc.bookingservice.model.Booking;

public interface BookingRepository extends JpaRepository<Booking,Long>{
	 Optional<Booking> findByUserId(Long userId);
	    List<Booking> findByFlightId(String flightId);

}
