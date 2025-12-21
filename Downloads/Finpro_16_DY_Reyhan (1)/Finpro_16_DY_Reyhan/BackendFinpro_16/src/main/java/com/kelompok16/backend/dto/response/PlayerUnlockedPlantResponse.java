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
public class PlayerUnlockedPlantResponse {
    
    private Long id;
    private Long playerId;
    private UnlockablePlantResponse plant;
    private LocalDateTime unlockedAt;
}
