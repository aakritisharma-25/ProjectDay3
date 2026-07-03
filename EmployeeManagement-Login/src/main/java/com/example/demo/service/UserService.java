package com.example.demo.service;

import java.util.Optional;

import com.example.demo.model.User;

public interface UserService {
    User registerUser(User user);
    Optional<User> validateLogin(String username, String password);
    boolean usernameExists(String username);
}