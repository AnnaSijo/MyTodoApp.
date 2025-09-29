package com.example.MyTodoApp.service;

import com.example.MyTodoApp.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    // In-memory list to store users for testing
    private List<User> users = new ArrayList<>();

    // Register a new user
    public User register(User user) {
        // Check if username already exists
        for (User u : users) {
            if (u.getUsername().equals(user.getUsername())) {
                return null; // username already taken
            }
        }
        users.add(user);
        return user;
    }

    // Login user by username and password
    public User login(String username, String password) {
        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return u; // login successful
            }
        }
        return null; // invalid credentials
    }

    // Optional: get all users
    public List<User> getAllUsers() {
        return users;
    }
}
