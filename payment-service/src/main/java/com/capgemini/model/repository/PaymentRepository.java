package com.capgemini.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.capgemini.model.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {

    boolean existsByOrderId(Integer orderId);
}