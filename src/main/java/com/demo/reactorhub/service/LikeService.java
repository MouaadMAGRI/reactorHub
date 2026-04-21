package com.demo.reactorhub.service;

import com.demo.reactorhub.model.Like;
import com.demo.reactorhub.model.User;
import com.demo.reactorhub.model.Video;
import com.demo.reactorhub.repository.LikeRepository;
import com.demo.reactorhub.repository.UserRepository;
import com.demo.reactorhub.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LikeService {

    private final LikeRepository likeRepository;
    private final UserRepository userRepository;
    private final VideoRepository videoRepository;

    // ❤️ Toggle Like (Like / Unlike)
    public String toggleLike(Long userId, Long videoId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Video video = videoRepository.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Video not found"));

        return likeRepository.findByUserAndVideo(user, video)
                .map(existingLike -> {
                    // ❌ Unlike
                    likeRepository.delete(existingLike);
                    return "Unliked";
                })
                .orElseGet(() -> {
                    // ❤️ Like
                    Like like = new Like();
                    like.setUser(user);
                    like.setVideo(video);

                    likeRepository.save(like);

                    return "Liked";
                });
    }

    // 📊 Get number of likes
    public long getLikesCount(Long videoId) {
        Video video = videoRepository.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Video not found"));

        return likeRepository.countByVideo(video);
    }
}