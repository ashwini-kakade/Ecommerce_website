package com.restyleApp.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.restyleApp.entity.User;

public interface UserDao extends JpaRepository<User, Long> {
    User findByEmail(String email);
    User findByEmailAndPassword(String email, String password);
}