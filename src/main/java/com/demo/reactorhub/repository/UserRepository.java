package com.demo.reactorhub.repository;

import com.demo.reactorhub.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // 🔍 Find user by email (useful for login later)
    Optional<User> findByEmail(String email);

    // 🔍 Check if email already exists
    boolean existsByEmail(String email);
}