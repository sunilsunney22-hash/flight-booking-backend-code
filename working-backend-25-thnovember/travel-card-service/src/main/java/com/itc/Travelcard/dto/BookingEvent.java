package com.itc.Travelcard.dto;

import java.math.BigDecimal;

public class BookingEvent {

    private Long userId;
    private Long cardId;
    private BigDecimal amount;

    public BookingEvent() {}

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getCardId() { return cardId; }
    public void setCardId(Long cardId) { this.cardId = cardId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
}
