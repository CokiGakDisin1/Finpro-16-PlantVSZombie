package com.kelompok16.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GameSessionResponse {
    
    private Long sessionId;
    private Long playerId;
    private String playerUsername;
    private Long timeSurvived;
    private Integer zombiesKilled;
    private Integer coinsCollected;
    private LocalDateTime playedAt;
}
