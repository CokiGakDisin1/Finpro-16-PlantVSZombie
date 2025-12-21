package com.kelompok16.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UnlockablePlantResponse {
    
    private Long plantId;
    private String plantKey;
    private String name;
    private String description;
    private Integer unlockCost;
    private String iconPath;
}
