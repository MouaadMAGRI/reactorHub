package com.demo.reactorhub.controller;

import com.demo.reactorhub.service.LikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/likes")
@RequiredArgsConstructor
public class LikeController {

    private final LikeService likeService;

    // ❤️ Toggle like
    @PostMapping
    public String toggleLike(@RequestParam Long userId,
                            @RequestParam Long videoId) {
        return likeService.toggleLike(userId, videoId);
    }

    // 📊 Get likes count
    @GetMapping("/count/{videoId}")
    public long getLikesCount(@PathVariable Long videoId) {
        return likeService.getLikesCount(videoId);
    }
}