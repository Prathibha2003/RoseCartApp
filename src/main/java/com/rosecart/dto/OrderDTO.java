package com.rosecart.dto;

public class OrderDTO {

    private Long userId;
    private Long roseId;
    private int quantity;
    private String occasion;
    private String deliveryDate;

    public OrderDTO() {}

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getRoseId() { return roseId; }
    public void setRoseId(Long roseId) { this.roseId = roseId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getOccasion() { return occasion; }
    public void setOccasion(String occasion) { this.occasion = occasion; }

    public String getDeliveryDate() { return deliveryDate; }
    public void setDeliveryDate(String deliveryDate) { this.deliveryDate = deliveryDate; }
}