package com.kelompok16.backend.controller;

import com.kelompok16.backend.dto.request.UnlockAchievementRequest;
import com.kelompok16.backend.dto.response.AchievementResponse;
import com.kelompok16.backend.dto.response.ApiResponse;
import com.kelompok16.backend.dto.response.PlayerAchievementResponse;
import com.kelompok16.backend.service.AchievementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/achievements")
@RequiredArgsConstructor
public class AchievementController {

    private final AchievementService achievementService;

    /**
     * Get all achievements
     * GET /api/achievements
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<AchievementResponse>>> getAllAchievements() {
        List<AchievementResponse> achievements = achievementService.getAllAchievements();
        return ResponseEntity.ok(ApiResponse.success(achievements));
    }

    /**
     * Get achievement by ID
     * GET /api/achievements/{achievementId}
     */
    @GetMapping("/{achievementId}")
    public ResponseEntity<ApiResponse<AchievementResponse>> getAchievementById(
            @PathVariable Long achievementId) {
        AchievementResponse achievement = achievementService.getAchievementById(achievementId);
        return ResponseEntity.ok(ApiResponse.success(achievement));
    }

    /**
     * Get achievement by key
     * GET /api/achievements/key/{achievementKey}
     */
    @GetMapping("/key/{achievementKey}")
    public ResponseEntity<ApiResponse<AchievementResponse>> getAchievementByKey(
            @PathVariable String achievementKey) {
        AchievementResponse achievement = achievementService.getAchievementByKey(achievementKey);
        return ResponseEntity.ok(ApiResponse.success(achievement));
    }

    /**
     * Unlock achievement for a player
     * POST /api/achievements/unlock
     */
    @PostMapping("/unlock")
    public ResponseEntity<ApiResponse<PlayerAchievementResponse>> unlockAchievement(
            @Valid @RequestBody UnlockAchievementRequest request) {
        PlayerAchievementResponse result = achievementService.unlockAchievement(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Achievement unlocked successfully", result));
    }

    /**
     * Get unlocked achievements for a player
     * GET /api/achievements/player/{playerId}
     */
    @GetMapping("/player/{playerId}")
    public ResponseEntity<ApiResponse<List<AchievementResponse>>> getPlayerAchievements(
            @PathVariable Long playerId) {
        List<AchievementResponse> achievements = achievementService.getUnlockedAchievementsForPlayer(playerId);
        return ResponseEntity.ok(ApiResponse.success(achievements));
    }

    /**
     * Get detailed unlocked achievements with timestamps for a player
     * GET /api/achievements/player/{playerId}/details
     */
    @GetMapping("/player/{playerId}/details")
    public ResponseEntity<ApiResponse<List<PlayerAchievementResponse>>> getPlayerAchievementDetails(
            @PathVariable Long playerId) {
        List<PlayerAchievementResponse> achievements = achievementService.getPlayerAchievements(playerId);
        return ResponseEntity.ok(ApiResponse.success(achievements));
    }

    /**
     * Check if a player has unlocked a specific achievement
     * GET /api/achievements/player/{playerId}/check/{achievementKey}
     */
    @GetMapping("/player/{playerId}/check/{achievementKey}")
    public ResponseEntity<ApiResponse<Boolean>> checkAchievementUnlocked(
            @PathVariable Long playerId,
            @PathVariable String achievementKey) {
        boolean unlocked = achievementService.isAchievementUnlocked(playerId, achievementKey);
        return ResponseEntity.ok(ApiResponse.success(unlocked));
    }
}
