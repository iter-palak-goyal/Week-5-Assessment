package com.capgemini.model.dto;

import java.io.Serializable;

public class ShippingDTO implements Serializable {

    private Integer id;
    private Integer deliveryId;
    private String address;
    private String estimatedTime;

    public ShippingDTO() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getDeliveryId() { return deliveryId; }
    public void setDeliveryId(Integer deliveryId) { this.deliveryId = deliveryId; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getEstimatedTime() { return estimatedTime; }
    public void setEstimatedTime(String estimatedTime) { this.estimatedTime = estimatedTime; }
}