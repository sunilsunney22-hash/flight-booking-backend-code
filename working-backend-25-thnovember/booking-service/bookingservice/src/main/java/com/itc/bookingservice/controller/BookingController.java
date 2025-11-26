package com.itc.bookingservice.controller;
import com.itc.bookingservice.exception.InsufficientBalanceException;
import com.itc.bookingservice.model.Booking;


import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.itc.bookingservice.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin
public class BookingController {
	private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    public static class BookingRequest {
    	private Long userId;
    	private Long cardId;
        private String flightId;
        private double amount;
        
        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }
        
        public Long getCardId() {return cardId; }
        public void setCardId(Long cardId) {this.cardId = cardId;}

        public String getFlightId() { return flightId; }
        public void setFlightId(String flightId) { this.flightId = flightId; }

        public double getAmount() { return amount; }
        public void setAmount(double amount) { this.amount = amount; }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody BookingRequest req)  {
    	
        Booking booking;
		try {
			booking = service.createBooking(req.getUserId(), req.getCardId(), req.getFlightId(), req.getAmount());
			  return ResponseEntity.status(HttpStatus.CREATED).body(booking);
		} catch (InsufficientBalanceException e) {
			  return new ResponseEntity(e.getMessage(),HttpStatus.NOT_FOUND);
		}

      
    }
    @GetMapping
    public List<Booking> list() {
        return service.getBookings();
    }

    @GetMapping("/{userid}")
    public ResponseEntity<Booking> get(@PathVariable("userid") Long userid) {
        return service.getBooking(userid)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    


}
