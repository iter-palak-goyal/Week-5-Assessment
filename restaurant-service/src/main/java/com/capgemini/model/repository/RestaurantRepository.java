package com.capgemini.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.capgemini.model.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Integer> {
}