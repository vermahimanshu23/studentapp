package com.example.studentapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.studentapp.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByUsername(String username);
}









