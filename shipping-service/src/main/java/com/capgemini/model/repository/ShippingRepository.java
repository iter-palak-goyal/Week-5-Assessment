package com.capgemini.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.capgemini.model.entity.Shipping;

public interface ShippingRepository extends JpaRepository<Shipping, Integer> {

    boolean existsByDeliveryId(Integer deliveryId);
}