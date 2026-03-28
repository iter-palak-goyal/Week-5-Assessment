package com.capgemini.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.capgemini.model.dto.PaymentDTO;
import com.capgemini.model.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService service;

    @PostMapping
    public Object makePayment(@RequestBody PaymentDTO dto) {
        return service.makePayment(dto);
    }
}