package com.demo.reactorhub.repository;

import com.demo.reactorhub.model.ReactorProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReactorProfileRepository extends JpaRepository<ReactorProfile, Long> {
}