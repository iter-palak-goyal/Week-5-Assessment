package com.capgemini.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.capgemini.model.dto.OrderDTO;
import com.capgemini.model.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService service;

    @PostMapping("/place")
    public Object placeOrder(@RequestBody OrderDTO dto) {
        return service.createOrderAndPay(dto);
    }
}