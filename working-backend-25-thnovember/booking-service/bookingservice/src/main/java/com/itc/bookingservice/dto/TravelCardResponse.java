package com.itc.bookingservice.dto;

public class TravelCardResponse {
    private Long userId;
    private Long cardId;
    private String status;
    private Double amount;

    public TravelCardResponse() {}

    public TravelCardResponse(Long userId, Long cardId, String status, Double amount) {
        this.userId = userId;
        this.cardId = cardId;
        this.status = status;
        this.amount = amount;
    }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getCardId() { return cardId; }
    public void setCardId(Long cardId) { this.cardId = cardId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
}
	


