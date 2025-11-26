package com.itc.Travelcard.kafka;

import com.google.gson.Gson;
import com.itc.Travelcard.dto.BookingEvent;
import com.itc.Travelcard.service.TravelCardService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class BookingEventListener {

    private final TravelCardService travelCardService;
    private final Gson gson = new Gson();

    public BookingEventListener(TravelCardService travelCardService) {
        this.travelCardService = travelCardService;
    }

    @KafkaListener(
            topics = "Booking",
            groupId = "travelcard-group"
    )
    public void consumeBookingEvent(String message) {

        System.out.println("[Travelcard] Raw Kafka message: " + message);

        try {
            BookingEvent bookingEvent = gson.fromJson(message, BookingEvent.class);

            System.out.println("[Travelcard] Parsed event: " + bookingEvent);

            travelCardService.handleBookingEvent(
                    bookingEvent.getUserId(),
                    bookingEvent.getCardId(),
                    bookingEvent.getAmount().doubleValue()
            );

            System.out.println("[Travelcard] Successfully debited");

        } catch (Exception e) {
            System.err.println("[Travelcard] Error processing booking: " + e.getMessage());
        }
    }
}
