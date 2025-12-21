package com.kelompok16.backend.controller;

import com.kelompok16.backend.dto.request.UnlockPlantRequest;
import com.kelompok16.backend.dto.response.ApiResponse;
import com.kelompok16.backend.dto.response.PlayerUnlockedPlantResponse;
import com.kelompok16.backend.dto.response.UnlockablePlantResponse;
import com.kelompok16.backend.service.PlantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plants")
@RequiredArgsConstructor
public class PlantController {

    private final PlantService plantService;

    /**
     * Get all unlockable plants
     * GET /api/plants
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<UnlockablePlantResponse>>> getAllUnlockablePlants() {
        List<UnlockablePlantResponse> plants = plantService.getAllUnlockablePlants();
        return ResponseEntity.ok(ApiResponse.success(plants));
    }

    /**
     * Get plant by ID
     * GET /api/plants/{plantId}
     */
    @GetMapping("/{plantId}")
    public ResponseEntity<ApiResponse<UnlockablePlantResponse>> getPlantById(@PathVariable Long plantId) {
        UnlockablePlantResponse plant = plantService.getPlantById(plantId);
        return ResponseEntity.ok(ApiResponse.success(plant));
    }

    /**
     * Get plant by key
     * GET /api/plants/key/{plantKey}
     */
    @GetMapping("/key/{plantKey}")
    public ResponseEntity<ApiResponse<UnlockablePlantResponse>> getPlantByKey(@PathVariable String plantKey) {
        UnlockablePlantResponse plant = plantService.getPlantByKey(plantKey);
        return ResponseEntity.ok(ApiResponse.success(plant));
    }

    /**
     * Unlock a plant for a player
     * POST /api/plants/unlock
     */
    @PostMapping("/unlock")
    public ResponseEntity<ApiResponse<PlayerUnlockedPlantResponse>> unlockPlant(
            @Valid @RequestBody UnlockPlantRequest request) {
        PlayerUnlockedPlantResponse result = plantService.unlockPlant(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Plant unlocked successfully", result));
    }

    /**
     * Get unlocked plants for a player
     * GET /api/plants/player/{playerId}
     */
    @GetMapping("/player/{playerId}")
    public ResponseEntity<ApiResponse<List<UnlockablePlantResponse>>> getPlayerUnlockedPlants(
            @PathVariable Long playerId) {
        List<UnlockablePlantResponse> plants = plantService.getUnlockedPlantsForPlayer(playerId);
        return ResponseEntity.ok(ApiResponse.success(plants));
    }

    /**
     * Get detailed unlocked plants with timestamps for a player
     * GET /api/plants/player/{playerId}/details
     */
    @GetMapping("/player/{playerId}/details")
    public ResponseEntity<ApiResponse<List<PlayerUnlockedPlantResponse>>> getPlayerUnlockedPlantDetails(
            @PathVariable Long playerId) {
        List<PlayerUnlockedPlantResponse> plants = plantService.getPlayerUnlockedPlants(playerId);
        return ResponseEntity.ok(ApiResponse.success(plants));
    }

    /**
     * Check if a player has unlocked a specific plant
     * GET /api/plants/player/{playerId}/check/{plantKey}
     */
    @GetMapping("/player/{playerId}/check/{plantKey}")
    public ResponseEntity<ApiResponse<Boolean>> checkPlantUnlocked(
            @PathVariable Long playerId,
            @PathVariable String plantKey) {
        boolean unlocked = plantService.isPlantUnlocked(playerId, plantKey);
        return ResponseEntity.ok(ApiResponse.success(unlocked));
    }
}
