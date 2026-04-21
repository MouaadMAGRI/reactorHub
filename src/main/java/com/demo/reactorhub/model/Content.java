package com.demo.reactorhub.model;

import com.demo.reactorhub.model.enums.ContentType;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "contents")
public class Content {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Example: Naruto, One Piece, FIFA
    @Column(nullable = false, unique = true)
    private String title;

    // ANIME / GAME / SERIES
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ContentType type;

    // Optional: image for UI
    private String coverImageUrl;

    // 🔗 One content → many videos
    @OneToMany(mappedBy = "content", fetch = FetchType.LAZY)
    private List<Video> videos;
}