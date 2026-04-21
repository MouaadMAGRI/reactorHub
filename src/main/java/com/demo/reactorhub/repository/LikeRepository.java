package com.demo.reactorhub.repository;

import com.demo.reactorhub.model.Like;
import com.demo.reactorhub.model.User;
import com.demo.reactorhub.model.Video;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LikeRepository extends JpaRepository<Like, Long> {

    Optional<Like> findByUserAndVideo(User user, Video video);

    long countByVideo(Video video);
}