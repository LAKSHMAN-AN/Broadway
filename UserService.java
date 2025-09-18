package com.example.broadway.service;

import org.springframework.stereotype.Service;
import com.example.broadway.model.User;
import com.example.broadway.repository.UserRepository;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User save(User user) {
        return userRepository.save(user);
    }

    public Optional<User> login(String email, String password) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isPresent() && userOpt.get().getPassword().equals(password)) {
            return userOpt;
        }
        return Optional.empty();
    }

    // 👇 THIS IS THE METHOD your BookingController needs
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }
}