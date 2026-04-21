package com.demo.reactorhub.service;

import com.demo.reactorhub.model.User;
import com.demo.reactorhub.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    // ➕ Create user
    public User createUser(User user) {
        return userRepository.save(user);
    }

    // 📄 Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // 🔍 Get user by ID
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}