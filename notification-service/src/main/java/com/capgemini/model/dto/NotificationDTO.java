package com.capgemini.model.dto;

import java.io.Serializable;

public class NotificationDTO implements Serializable {

    private Integer id;
    private Integer orderId;
    private String message;

    public NotificationDTO() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getOrderId() { return orderId; }
    public void setOrderId(Integer orderId) { this.orderId = orderId; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}