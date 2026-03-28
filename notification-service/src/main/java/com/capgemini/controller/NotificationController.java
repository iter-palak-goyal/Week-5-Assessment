package com.capgemini.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.capgemini.model.dto.NotificationDTO;
import com.capgemini.model.service.NotificationService;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    @Autowired
    private NotificationService service;

    @PostMapping
    public Object sendNotification(@RequestBody NotificationDTO dto) {
        return service.sendNotification(dto);
    }
}