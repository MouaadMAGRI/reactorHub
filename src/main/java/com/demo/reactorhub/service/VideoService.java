package com.demo.reactorhub.service;

import com.demo.reactorhub.model.Content;
import com.demo.reactorhub.model.ReactorProfile;
import com.demo.reactorhub.model.Video;
import com.demo.reactorhub.repository.ContentRepository;
import com.demo.reactorhub.repository.ReactorProfileRepository;
import com.demo.reactorhub.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VideoService {

    private final VideoRepository videoRepository;
    private final ReactorProfileRepository reactorProfileRepository;
    private final ContentRepository contentRepository;

    // ➕ Add video
    public Video addVideo(Video video, Long reactorId, Long contentId) {

        ReactorProfile reactor = reactorProfileRepository.findById(reactorId)
                .orElseThrow(() -> new RuntimeException("Reactor not found"));

        Content content = contentRepository.findById(contentId)
                .orElseThrow(() -> new RuntimeException("Content not found"));

        video.setReactorProfile(reactor);
        video.setContent(content);

        return videoRepository.save(video);
    }

    // 📄 Get all videos
    public List<Video> getAllVideos() {
        return videoRepository.findAll();
    }

    // 🔍 Get video by ID
    public Video getVideoById(Long id) {
        return videoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Video not found"));
    }
}