package com.itc.Travelcard.service;

import com.itc.Travelcard.dto.CreateTravelCardRequest;
import com.itc.Travelcard.dto.TravelCardResponse;


import java.util.List;

public interface TravelCardService {
    TravelCardResponse createTravelCard(CreateTravelCardRequest request);
    TravelCardResponse approveCard(Long cardId);
    void handleBookingEvent(Long userId, Long cardId, Double bookingAmount);
    List<TravelCardResponse> getAllTravelCards();
    TravelCardResponse getTravelCardsByUserId(Long userId);
}