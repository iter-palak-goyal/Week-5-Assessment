package com.capgemini.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.capgemini.model.dto.DeliveryDTO;
import com.capgemini.model.service.DeliveryService;

@RestController
@RequestMapping("/delivery")
public class DeliveryController {

    @Autowired
    private DeliveryService service;

    @PostMapping
    public Object createDelivery(@RequestBody DeliveryDTO dto) {
        return service.createDelivery(dto);
    }
}