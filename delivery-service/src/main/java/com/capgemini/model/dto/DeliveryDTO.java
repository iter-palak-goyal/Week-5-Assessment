package com.capgemini.model.dto;

import java.io.Serializable;

public class DeliveryDTO implements Serializable {

    private Integer id;
    private Integer orderId;
    private String deliveryPartner;
    private String status;

    public DeliveryDTO() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getOrderId() { return orderId; }
    public void setOrderId(Integer orderId) { this.orderId = orderId; }

    public String getDeliveryPartner() { return deliveryPartner; }
    public void setDeliveryPartner(String deliveryPartner) { this.deliveryPartner = deliveryPartner; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}	