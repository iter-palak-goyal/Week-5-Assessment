package com.capgemini.model.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.model.dto.OrderDTO;
import com.capgemini.model.dto.PaymentRequest;
import com.capgemini.model.dto.PaymentResponse;
import com.capgemini.model.entity.Order;
import com.capgemini.model.repository.OrderRepository;
import com.capgemini.model.feignclient.PaymentClient;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repo;

    @Autowired
    private PaymentClient paymentClient;

    public Object createOrderAndPay(OrderDTO dto) {

        Order order = new Order();
        order.setUserId(dto.getUserId());
        order.setRestaurantId(dto.getRestaurantId());
        order.setItem(dto.getItem());
        order.setAmount(dto.getAmount());
        order.setPaymentDone(false);

        Order saved = repo.save(order);

        PaymentRequest paymentRequest = new PaymentRequest();
        paymentRequest.setOrderId(saved.getId());
        paymentRequest.setMode("UPI");
        paymentRequest.setStatus("SUCCESS");

        PaymentResponse paymentResponse = paymentClient.makePayment(paymentRequest);

        if (paymentResponse != null) {
            saved.setPaymentDone(true);
            repo.save(saved);
        }

        OrderDTO response = new OrderDTO();
        response.setId(saved.getId());
        response.setUserId(saved.getUserId());
        response.setRestaurantId(saved.getRestaurantId());
        response.setItem(saved.getItem());
        response.setAmount(saved.getAmount());
        response.setPaymentDone(saved.getPaymentDone());

        return response;
    }
}