package com.demo.reactorhub.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class ReactorProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user; // Le compte utilisateur qui possède cette "chaîne"

    private String channelName;
    private String bio;

    @Column(nullable = false)
    private Long subscriberCount = 0L;

    // Lien vers les vidéos postées par ce réacteur
    @OneToMany(mappedBy = "reactorProfile", cascade = CascadeType.ALL)
    private List<Video> videos;
}
