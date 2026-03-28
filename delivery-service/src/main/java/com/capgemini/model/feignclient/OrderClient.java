package com.capgemini.model.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import com.capgemini.model.dto.OrderResponse;

@FeignClient(name = "ORDER-SERVICE")
public interface OrderClient {

    @GetMapping("/orders/{id}")
    OrderResponse getOrderById(@PathVariable Integer id);
}