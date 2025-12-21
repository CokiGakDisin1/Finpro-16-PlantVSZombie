package com.kelompok16.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlayerResponse {
    
    private Long playerId;
    private String username;
    private LocalDateTime createdAt;
    private Long coins;
    private Long diamonds;
    private Integer totalGamesPlayed;
    private Integer totalSessions;
    private Long totalCoinsCollected;
    private Integer totalZombiesKilled;
    private Long longestSurvivalTime;
    private List<String> unlockedAchievementKeys;
    private List<String> unlockedPlantKeys;
}
