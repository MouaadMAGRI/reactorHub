package com.demo.reactorhub.repository;

import com.demo.reactorhub.model.Content;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContentRepository extends JpaRepository<Content, Long> {
}