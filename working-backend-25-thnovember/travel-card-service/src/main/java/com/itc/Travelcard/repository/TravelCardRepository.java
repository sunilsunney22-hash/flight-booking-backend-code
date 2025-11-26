package com.itc.Travelcard.repository;

import com.itc.Travelcard.model.TravelCard;


import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TravelCardRepository extends JpaRepository<TravelCard, Long> {
    


TravelCard findByUserId(Long userId);

Optional<TravelCard> findByCardIdAndUserId(Long cardId, Long userId);

boolean existsByUserIdAndAmountGreaterThan(Long userId, Double amount);

}