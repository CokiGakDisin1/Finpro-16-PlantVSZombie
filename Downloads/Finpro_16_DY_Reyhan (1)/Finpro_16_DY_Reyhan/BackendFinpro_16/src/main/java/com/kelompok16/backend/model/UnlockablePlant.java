package com.kelompok16.backend.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "unlockable_plants")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UnlockablePlant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long plantId;

    @Column(unique = true, nullable = false)
    private String plantKey; // e.g., "CHERRY_BOMB", "JALAPENO"

    @Column(nullable = false)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private Integer unlockCost; // Cost in coins to unlock

    @Column
    private String iconPath;

    @OneToMany(mappedBy = "plant", cascade = CascadeType.ALL)
    @Builder.Default
    private List<PlayerUnlockedPlant> playerUnlocks = new ArrayList<>();
}
