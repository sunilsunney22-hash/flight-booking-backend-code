package com.itc.Travelcard.model;

import jakarta.persistence.*;

@Entity
@Table(name = "travel_cards")
public class TravelCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cardId;

    private Long userId;
    private String address;
    private Double amount;
    private String status;

    public TravelCard() {}

    public TravelCard(Long cardId, Long userId, String address, Double amount, String status) {
        this.cardId = cardId;
        this.userId = userId;
        this.address = address;
        this.amount = amount;
        this.status = status;
    }

    // Getters and Setters

    public Long getCardId() { return cardId; }
    public void setCardId(Long cardId) { this.cardId = cardId; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}