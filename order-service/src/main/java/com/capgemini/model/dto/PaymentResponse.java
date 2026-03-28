package com.capgemini.model.dto;

import java.io.Serializable;

public class PaymentResponse implements Serializable {

    private Integer id;
    private Integer orderId;
    private String mode;
    private String status;

    public PaymentResponse() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getOrderId() { return orderId; }
    public void setOrderId(Integer orderId) { this.orderId = orderId; }

    public String getMode() { return mode; }
    public void setMode(String mode) { this.mode = mode; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}