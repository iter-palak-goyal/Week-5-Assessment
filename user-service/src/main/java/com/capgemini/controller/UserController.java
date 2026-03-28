package com.capgemini.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.capgemini.model.dto.UserDTO;
import com.capgemini.model.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping
    public UserDTO createUser(@RequestBody UserDTO dto) {
        return service.createUser(dto);
    }
}