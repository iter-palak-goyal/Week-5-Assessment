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
public class Shipping implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true)
    @NotNull
    private Integer deliveryId;

    @NotNull
    private String address;

    @NotNull
    private String estimatedTime;

    public Shipping() {
        super();
    }

    public Shipping(Integer id, Integer deliveryId, String address, String estimatedTime) {
        super();
        this.id = id;
        this.deliveryId = deliveryId;
        this.address = address;
        this.estimatedTime = estimatedTime;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getDeliveryId() { return deliveryId; }
    public void setDeliveryId(Integer deliveryId) { this.deliveryId = deliveryId; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getEstimatedTime() { return estimatedTime; }
    public void setEstimatedTime(String estimatedTime) { this.estimatedTime = estimatedTime; }
}