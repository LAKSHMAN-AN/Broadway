package com.example.broadway.controller;

import org.springframework.web.bind.annotation.*;
import com.example.broadway.model.User;
import com.example.broadway.service.UserService;

import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) { 
        this.userService = userService; 
    }

    @PostMapping("/signup")
    public User signup(@RequestBody User user) { 
        return userService.save(user); 
    }

    @PostMapping("/login")
    public User login(@RequestBody User user) {
        Optional<User> loggedIn = userService.login(user.getEmail(), user.getPassword());
        return loggedIn.orElse(null);
    }
}