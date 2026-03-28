package com.capgemini.model.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.model.dto.ShippingDTO;
import com.capgemini.model.entity.Shipping;
import com.capgemini.model.repository.ShippingRepository;

@Service
public class ShippingService {

    @Autowired
    private ShippingRepository repo;

    public Object createShipping(ShippingDTO dto) {

        if (repo.existsByDeliveryId(dto.getDeliveryId())) {
            return "ERROR: Shipping already exists for this delivery";
        }

        Shipping shipping = new Shipping();
        shipping.setDeliveryId(dto.getDeliveryId());
        shipping.setAddress(dto.getAddress());
        shipping.setEstimatedTime(dto.getEstimatedTime());

        Shipping saved = repo.save(shipping);

        ShippingDTO response = new ShippingDTO();
        response.setId(saved.getId());
        response.setDeliveryId(saved.getDeliveryId());
        response.setAddress(saved.getAddress());
        response.setEstimatedTime(saved.getEstimatedTime());

        return response;
    }
}