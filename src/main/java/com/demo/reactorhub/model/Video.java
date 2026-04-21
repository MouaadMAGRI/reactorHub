package com.demo.reactorhub.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Video {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    @Column(nullable = false)
    private String videoUrl;

    private String thumbnailUrl;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private Long views = 0L;

    // 👤 Creator
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reactor_profile_id", nullable = false)
    private ReactorProfile reactorProfile;

    // 🎬 Content (Anime/Game/Series)
    /**
     * 
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "content_id", nullable = false)
    private Content content;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    // Tu pourras ajouter plus tard les relations pour les likes et commentaires
}
