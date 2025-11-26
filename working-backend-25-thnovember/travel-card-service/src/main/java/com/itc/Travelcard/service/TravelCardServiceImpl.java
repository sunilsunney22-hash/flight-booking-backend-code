package com.itc.Travelcard.service;

import com.itc.Travelcard.dto.CreateTravelCardRequest;
import com.itc.Travelcard.dto.TravelCardResponse;
import com.itc.Travelcard.dto.BookingEvent;
import com.itc.Travelcard.exception.CardNotFoundException;
import com.itc.Travelcard.exception.InsufficientBalanceException;
import com.itc.Travelcard.model.TravelCard;
import com.itc.Travelcard.repository.TravelCardRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TravelCardServiceImpl implements TravelCardService {

    private final TravelCardRepository travelCardRepository;

    public TravelCardServiceImpl(TravelCardRepository travelCardRepository) {
        this.travelCardRepository = travelCardRepository;
    }

    // User cannot create card if they have a TravelCard with positive balance
    @Override
    public TravelCardResponse createTravelCard(CreateTravelCardRequest request) {
        boolean cardExists = travelCardRepository.existsByUserIdAndAmountGreaterThan(request.getUserId(), 0.0);
        if (cardExists) {
            throw new IllegalStateException(
                "Cannot create another Travel Card until existing card amount is zero."
            );
        }
        TravelCard card = new TravelCard();
        card.setUserId(request.getUserId());
        card.setAddress(request.getAddress());
        card.setAmount(request.getAmount());
        card.setStatus("PENDING");
        TravelCard saved = travelCardRepository.save(card);
        return new TravelCardResponse(
                saved.getUserId(), saved.getCardId(), saved.getStatus(), saved.getAmount()
        );
    }

    @Override
    @Transactional
    public TravelCardResponse approveCard(Long cardId) {
        TravelCard card = travelCardRepository.findById(cardId)
                .orElseThrow(() -> new CardNotFoundException("Card not found: " + cardId));
        card.setStatus("APPROVED");
        travelCardRepository.save(card);
        return new TravelCardResponse(
                card.getUserId(), card.getCardId(), card.getStatus(), card.getAmount()
        );
    }

    /**
     * Consumes booking events from Kafka.
     * Deducts 'bookingAmount' from the specified user's approved card only if it has enough balance.
     */
    @Override
    @Transactional
    public void handleBookingEvent(Long userId, Long cardId, Double bookingAmount) {
        System.out.println("[Travelcard]  handleBookingEvent called with userId=" +
                userId + ", cardId=" + cardId + ", amount=" + bookingAmount);

        Optional<TravelCard> optionalCard =
                travelCardRepository.findByCardIdAndUserId(cardId, userId);


        if (!optionalCard.isPresent()) {
            System.err.println("[Travelcard]  TravelCard not found for user/card: " + userId + "/" + cardId);
            throw new CardNotFoundException("TravelCard not found for user/card: " + userId + "/" + cardId);
        }

        TravelCard card = optionalCard.get();
        System.out.println("[Travelcard]  Before booking, card balance = " + card.getAmount() +
                ", status=" + card.getStatus());

        if (!"APPROVED".equalsIgnoreCase(card.getStatus())) {
            System.err.println("[Travelcard]  Card is not APPROVED. Current status = " + card.getStatus());
            throw new IllegalStateException("TravelCard must be APPROVED before using for bookings.");
        }

        if (card.getAmount() < bookingAmount) {
            System.err.println("[Travelcard]  Insufficient balance. Have " +
                    card.getAmount() + ", need " + bookingAmount);
            throw new InsufficientBalanceException(
                    "Not enough balance for booking. CardId: " + cardId +
                            ", Available: " + card.getAmount() +
                            ", Requested: " + bookingAmount
            );
        }

        card.setAmount(card.getAmount() - bookingAmount);
        travelCardRepository.save(card);

        System.out.println("[Travelcard]  After booking, new card balance = " + card.getAmount());
    }


    // Admin: Get all travel cards
    @Override
    public List<TravelCardResponse> getAllTravelCards() {
        List<TravelCard> cards = travelCardRepository.findAll();
        List<TravelCardResponse> responses = new ArrayList<>();
        for (TravelCard card : cards) {
            responses.add(new TravelCardResponse(
                card.getUserId(), card.getCardId(), card.getStatus(), card.getAmount()
            ));
        }
        return responses;
    }

    // User: Get cards by userId
    @Override

    public TravelCardResponse getTravelCardsByUserId(Long userId) {
 
        TravelCard card = travelCardRepository.findByUserId(userId);
 
        if (card == null) {

            // Nothing found → give a clear 404 instead of NPE

            throw new ResponseStatusException(

                    HttpStatus.NOT_FOUND,

                    "No travel card found for userId: " + userId

            );

        }
 
        return new TravelCardResponse(

                card.getUserId(),

                card.getCardId(),

                card.getStatus(),

                card.getAmount()

        );

    }

}
 
