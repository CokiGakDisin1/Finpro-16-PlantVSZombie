package com.kelompok16.backend.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubmitGameSessionRequest {
    
    @NotNull(message = "Player ID is required")
    private Long playerId;
    
    @NotNull(message = "Time survived is required")
    @Min(value = 0, message = "Time survived cannot be negative")
    private Long timeSurvived;
    
    @NotNull(message = "Zombies killed is required")
    @Min(value = 0, message = "Zombies killed cannot be negative")
    private Integer zombiesKilled;
    
    @NotNull(message = "Coins collected is required")
    @Min(value = 0, message = "Coins collected cannot be negative")
    private Integer coinsCollected;
}
