package com.capgemini.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.capgemini.model.entity.Delivery;

public interface DeliveryRepository extends JpaRepository<Delivery, Integer> {

    boolean existsByOrderId(Integer orderId);
}