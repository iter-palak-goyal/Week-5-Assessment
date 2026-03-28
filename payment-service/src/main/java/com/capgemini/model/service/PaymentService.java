package com.capgemini.model.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.model.dto.PaymentDTO;
import com.capgemini.model.entity.Payment;
import com.capgemini.model.repository.PaymentRepository;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository repo;

    public Object makePayment(PaymentDTO dto) {

        if (repo.existsByOrderId(dto.getOrderId())) {
            return "ERROR: Payment already exists for this order";
        }

        
        Payment payment = new Payment();
        payment.setOrderId(dto.getOrderId());
        payment.setMode(dto.getMode());
        payment.setStatus(dto.getStatus());

        Payment saved = repo.save(payment);


        PaymentDTO response = new PaymentDTO();
        response.setId(saved.getId());
        response.setOrderId(saved.getOrderId());
        response.setMode(saved.getMode());
        response.setStatus(saved.getStatus());

        return response;
    }
}