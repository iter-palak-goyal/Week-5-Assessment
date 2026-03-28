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
public class Delivery implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true)
    @NotNull
    private Integer orderId;

    @NotNull
    private String deliveryPartner;

    @NotNull
    private String status;

    public Delivery() {
        super();
    }

    public Delivery(Integer id, Integer orderId, String deliveryPartner, String status) {
        super();
        this.id = id;
        this.orderId = orderId;
        this.deliveryPartner = deliveryPartner;
        this.status = status;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getOrderId() { return orderId; }
    public void setOrderId(Integer orderId) { this.orderId = orderId; }

    public String getDeliveryPartner() { return deliveryPartner; }
    public void setDeliveryPartner(String deliveryPartner) { this.deliveryPartner = deliveryPartner; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}