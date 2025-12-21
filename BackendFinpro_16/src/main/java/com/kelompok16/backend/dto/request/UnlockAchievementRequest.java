package com.kelompok16.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UnlockAchievementRequest {
    
    @NotNull(message = "Player ID is required")
    private Long playerId;
    
    @NotBlank(message = "Achievement key is required")
    private String achievementKey;
}
