package com.kelompok16.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AchievementResponse {
    
    private Long achievementId;
    private String achievementKey;
    private String name;
    private String description;
    private String iconPath;
}
