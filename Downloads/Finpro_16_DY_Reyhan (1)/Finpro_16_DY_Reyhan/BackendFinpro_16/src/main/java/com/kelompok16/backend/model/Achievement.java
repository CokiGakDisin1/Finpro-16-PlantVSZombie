package com.kelompok16.backend.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "achievements")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Achievement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long achievementId;

    @Column(unique = true, nullable = false)
    private String achievementKey; // e.g., "FIRST_ZOMBIE_KILL", "SURVIVE_5_WAVES"

    @Column(nullable = false)
    private String name;

    @Column(length = 500)
    private String description;

    @Column
    private String iconPath;

    @OneToMany(mappedBy = "achievement", cascade = CascadeType.ALL)
    @Builder.Default
    private List<PlayerAchievement> playerAchievements = new ArrayList<>();
}
