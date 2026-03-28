package com.capgemini.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.capgemini.model.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
}