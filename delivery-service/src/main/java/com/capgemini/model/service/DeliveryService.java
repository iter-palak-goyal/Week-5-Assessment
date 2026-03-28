package com.capgemini.model.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.model.dto.DeliveryDTO;
import com.capgemini.model.dto.OrderResponse;
import com.capgemini.model.entity.Delivery;
import com.capgemini.model.repository.DeliveryRepository;
import com.capgemini.model.feignclient.OrderClient;

@Service
public class DeliveryService {

    @Autowired
    private DeliveryRepository repo;

    @Autowired
    private OrderClient orderClient;

    public Object createDelivery(DeliveryDTO dto) {

        if (repo.existsByOrderId(dto.getOrderId())) {
            return "ERROR: Delivery already exists for this order";
        }

	
        OrderResponse order = orderClient.getOrderById(dto.getOrderId());


        if (order == null || order.getPaymentDone() == false) {
            return "ERROR: Payment not completed. Cannot create delivery.";
        }


        Delivery delivery = new Delivery();
        delivery.setOrderId(dto.getOrderId());
        delivery.setDeliveryPartner(dto.getDeliveryPartner());
        delivery.setStatus(dto.getStatus());

        Delivery saved = repo.save(delivery);


        DeliveryDTO response = new DeliveryDTO();
        response.setId(saved.getId());
        response.setOrderId(saved.getOrderId());
        response.setDeliveryPartner(saved.getDeliveryPartner());
        response.setStatus(saved.getStatus());

        return response;
    }
}