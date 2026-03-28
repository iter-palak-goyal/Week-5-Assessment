package com.capgemini.model.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.model.dto.RestaurantDTO;
import com.capgemini.model.entity.Restaurant;
import com.capgemini.model.repository.RestaurantRepository;

@Service
public class RestaurantService {

    @Autowired
    private RestaurantRepository repo;

    public RestaurantDTO createRestaurant(RestaurantDTO dto) {

        Restaurant restaurant = new Restaurant();
        restaurant.setName(dto.getName());
        restaurant.setLocation(dto.getLocation());

        Restaurant saved = repo.save(restaurant);

        RestaurantDTO response = new RestaurantDTO();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setLocation(saved.getLocation());

        return response;
    }
}