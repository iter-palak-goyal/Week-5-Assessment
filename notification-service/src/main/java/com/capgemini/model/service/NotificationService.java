package com.capgemini.model.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.model.dto.NotificationDTO;
import com.capgemini.model.entity.Notification;
import com.capgemini.model.repository.NotificationRepository;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository repo;

    public Object sendNotification(NotificationDTO dto) {

        if (repo.existsByOrderId(dto.getOrderId())) {
            return "ERROR: Notification already exists for this order";
        }

        Notification notification = new Notification();
        notification.setOrderId(dto.getOrderId());
        notification.setMessage(dto.getMessage());

        Notification saved = repo.save(notification);

        NotificationDTO response = new NotificationDTO();
        response.setId(saved.getId());
        response.setOrderId(saved.getOrderId());
        response.setMessage(saved.getMessage());

        return response;
    }
}