package com.capgemini.model.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.model.dto.UserDTO;
import com.capgemini.model.entity.User;
import com.capgemini.model.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public UserDTO createUser(UserDTO dto) {

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setAddress(dto.getAddress());

        User saved = repo.save(user);

        UserDTO response = new UserDTO();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setEmail(saved.getEmail());
        response.setAddress(saved.getAddress());

        return response;
    }
}