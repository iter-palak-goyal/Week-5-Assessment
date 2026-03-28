package com.capgemini.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.capgemini.model.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Integer> {

    boolean existsByOrderId(Integer orderId);
}