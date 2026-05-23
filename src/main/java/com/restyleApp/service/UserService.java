package com.restyleApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.restyleApp.entity.User;
import com.restyleApp.repository.UserDao;

@Service
public class UserService {

    @Autowired
    private UserDao userDao;

    public User registerUser(User user) {
        // check if email already exists
        User existing = userDao.findByEmail(user.getEmail());
        if (existing != null) {
            throw new RuntimeException("Email already registered");
        }
        return userDao.save(user);
    }

    // LOGIN
    public User loginUser(String email, String password) {
        return userDao.findByEmailAndPassword(email, password);
    }

    // GET ALL
    public List<User> getAllUsers() {
        return userDao.findAll();
    }
}