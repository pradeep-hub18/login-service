package com.example.login.service;

import com.example.login.model.User;            
import com.example.login.repository.UserRepository; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
public class UserService {

    // Method for user registration
    public User registerUser(User user) {
        // Logic for registering a user
        return user;
    }

    // Method for user authentication
    public User authenticateUser(String username, String password) {
        // Logic for authenticating a user
        return null; // Replace with actual authentication logic
    }
}