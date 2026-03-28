package com.capgemini.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.capgemini.model.dto.ShippingDTO;
import com.capgemini.model.service.ShippingService;

@RestController
@RequestMapping("/shipping")
public class ShippingController {

    @Autowired
    private ShippingService service;

    @PostMapping
    public Object createShipping(@RequestBody ShippingDTO dto) {
        return service.createShipping(dto);
    }
}