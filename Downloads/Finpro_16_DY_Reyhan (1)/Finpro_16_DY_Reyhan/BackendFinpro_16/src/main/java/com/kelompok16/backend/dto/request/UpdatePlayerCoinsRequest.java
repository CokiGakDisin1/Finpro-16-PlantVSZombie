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
public class UpdatePlayerCoinsRequest {
    
    @NotNull(message = "Amount cannot be null")
    private Long amount;
    
    @NotNull(message = "Operation type cannot be null")
    private String operation; // "ADD" or "SUBTRACT"
}
