package com.demo.reactorhub.repository;

import com.demo.reactorhub.model.Video;
import com.demo.reactorhub.model.Content;
import com.demo.reactorhub.model.ReactorProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VideoRepository extends JpaRepository<Video, Long> {

    // 🔍 Get videos by reactor
    List<Video> findByReactorProfile(ReactorProfile reactorProfile);

    // 🔍 Get videos by content (anime/game/series)
    List<Video> findByContent(Content content);

    // 🔍 Search by title (for search bar)
    List<Video> findByTitleContainingIgnoreCase(String title);

    // 🔥 Trending (most viewed first)
    List<Video> findAllByOrderByViewsDesc();
}