package com.capgemini.model.entity;

import java.io.Serializable;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Order implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    private Integer userId;

    @NotNull
    private Integer restaurantId;

    @NotNull
    private String item;

    @NotNull
    private Double amount;

    @NotNull
    private Boolean paymentDone;

    public Order() {
        super();
    }

    public Order(Integer id, Integer userId, Integer restaurantId, String item, Double amount, Boolean paymentDone) {
        super();
        this.id = id;
        this.userId = userId;
        this.restaurantId = restaurantId;
        this.item = item;
        this.amount = amount;
        this.paymentDone = paymentDone;
    }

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