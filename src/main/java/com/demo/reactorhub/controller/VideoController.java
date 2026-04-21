package com.demo.reactorhub.controller;

import com.demo.reactorhub.model.Video;
import com.demo.reactorhub.service.VideoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videos")
@RequiredArgsConstructor
public class VideoController {

    private final VideoService videoService;

    // ➕ Add video
    @PostMapping
    public Video addVideo(@RequestBody Video video,
                          @RequestParam Long reactorId,
                          @RequestParam Long contentId) {
        return videoService.addVideo(video, reactorId, contentId);
    }

    // 📄 Get all videos
    @GetMapping
    public List<Video> getAllVideos() {
        return videoService.getAllVideos();
    }

    // 🔍 Get video
    @GetMapping("/{id}")
    public Video getVideo(@PathVariable Long id) {
        return videoService.getVideoById(id);
    }
}