package com.itc.bookingservice.model;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "bookings")
public class Booking {
	public enum Status { CONFIRMED, CANCELLED, PENDING }

    @Id
    private long userId;
    
    @Column(nullable = false)
    private long cardId;   

    @Column(nullable = false)
    private String flightId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    @Column(nullable = false)
    private double amount;

    @Column(name = "created_at")
    private Date createdAt;
    
    @Override
	public String toString() {
		return "Booking [userId=" + userId + ", cardId=" + cardId + ", flightId=" + flightId + ", status=" + status
				+ ", amount=" + amount + ", createdAt=" + createdAt + "]";
	}

	public Booking() {}

	public Booking(long userId, long cardId, String flightId, Status status, double amount,
			Date createdAt) {
		super();
		this.userId = userId;
		this.cardId = cardId;
		this.flightId = flightId;
		this.status = status;
		this.amount = amount;
		this.createdAt = createdAt;
	}

	public long getUserId() {
		return userId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
	}

	public long getCardId() {
		return cardId;
	}

	public void setCardId(long cardId) {
		this.cardId = cardId;
	}

	public String getFlightId() {
		return flightId;
	}

	public void setFlightId(String flightId) {
		this.flightId = flightId;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}
    
   
}
