package com.capgemini.model.dto;

import java.io.Serializable;

public class OrderResponse implements Serializable {

    private Integer id;
    private Integer userId;
    private Integer restaurantId;
    private String item;
    private Double amount;
    private Boolean paymentDone;

    public OrderResponse() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public Integer getRestaurantId() { return restaurantId; }
    public void setRestaurantId(Integer restaurantId) { this.restaurantId = restaurantId; }

    public String getItem() { return item; }
    public void setItem(String item) { this.item = item; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public Boolean getPaymentDone() { return paymentDone; }
    public void setPaymentDone(Boolean paymentDone) { this.paymentDone = paymentDone; }
}