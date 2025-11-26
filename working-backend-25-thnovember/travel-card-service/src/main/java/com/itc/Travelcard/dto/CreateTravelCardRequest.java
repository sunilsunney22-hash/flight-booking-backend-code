package com.itc.Travelcard.dto;

public class CreateTravelCardRequest {
    private Long userId;
    private String address;
    private Double amount;

    public CreateTravelCardRequest() {}

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
}