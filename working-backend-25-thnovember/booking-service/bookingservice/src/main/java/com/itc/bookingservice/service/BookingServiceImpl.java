package com.itc.bookingservice.service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.google.gson.Gson;
import com.itc.bookingservice.dto.TravelCardResponse;
import com.itc.bookingservice.exception.IdNotFoundException;
import com.itc.bookingservice.exception.InsufficientBalanceException;
import com.itc.bookingservice.model.Booking;
import com.itc.bookingservice.repository.BookingRepository;

import jakarta.transaction.Transactional;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private Gson gson;

    @Autowired
    private KafkaTemplate<String, String> kafkatemplate;

    private final BookingRepository bookingRepo;

    public BookingServiceImpl(BookingRepository bookingRepo) {
        this.bookingRepo = bookingRepo;
    }

    @Override
    @Transactional
    public Booking createBooking(Long userId, Long cardId, String flightId, double amount) throws InsufficientBalanceException {
    	RestTemplate resttemplate = new RestTemplate();
    	String url = ("http://localhost:8081/api/travelcards/user/"+ userId);
    	System.out.println(url);
    	TravelCardResponse obj=resttemplate.getForObject(url, TravelCardResponse.class);
    	System.out.println(obj.toString());
    	
    	double amountincard=obj.getAmount();

        // STEP 1 — Save as PENDING first
        Booking booking = new Booking();
        booking.setUserId(userId);
        booking.setCardId(cardId);
        booking.setFlightId(flightId);
        booking.setAmount(amount);
        booking.setStatus(Booking.Status.CONFIRMED);   // FIXED !!!
        booking.setCreatedAt(new Date());
        
        if(amountincard<amount)
        	throw new InsufficientBalanceException("Insufficient Balance!");
        else
        {

        Booking saved = bookingRepo.save(booking);

        // STEP 2 — Send only needed fields to TravelCard for validation
        Map<String, Object> event = new HashMap<>();
        event.put("userId", userId);
        event.put("cardId", cardId);
        event.put("amount", amount);

        try {
            kafkatemplate.send("Booking", gson.toJson(event));
            System.out.println("[BookingService] Sent Booking event to Kafka: " + gson.toJson(event));
        } catch (Exception e) {
            System.err.println("[BookingService] FAILED to send event to Kafka: " + e.getMessage());
        }

        return saved;
        }
    }

    @Override
    public List<Booking> getBookings() {
        return bookingRepo.findAll();
    }

    @Override
    public Optional<Booking> getBooking(Long userId) throws IdNotFoundException {
        Optional<Booking> booking = bookingRepo.findByUserId(userId);
        if (booking.isPresent()) return booking;
        throw new IdNotFoundException(userId);
    }
}
