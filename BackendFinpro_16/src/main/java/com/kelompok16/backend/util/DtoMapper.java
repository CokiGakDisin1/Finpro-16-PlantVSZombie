package com.kelompok16.backend.util;

import com.kelompok16.backend.dto.response.*;
import com.kelompok16.backend.model.*;

import java.util.stream.Collectors;

public class DtoMapper {

    private DtoMapper() {
    }

    public static PlayerResponse toPlayerResponse(Player player) {
        int totalSessions = player.getGameSessions() != null ? player.getGameSessions().size() : 0;
        
        long totalCoinsCollected = 0;
        int totalZombiesKilled = 0;
        long longestSurvivalTime = 0;
        
        if (player.getGameSessions() != null && !player.getGameSessions().isEmpty()) {
            for (GameSession session : player.getGameSessions()) {
                totalCoinsCollected += session.getCoinsCollected();
                totalZombiesKilled += session.getZombiesKilled();
                if (session.getTimeSurvived() > longestSurvivalTime) {
                    longestSurvivalTime = session.getTimeSurvived();
                }
            }
        }
        
        return PlayerResponse.builder()
                .playerId(player.getPlayerId())
                .username(player.getUsername())
                .createdAt(player.getCreatedAt())
                .coins(player.getCoins())
                .diamonds(player.getDiamonds())
                .totalGamesPlayed(player.getTotalGamesPlayed())
                .totalSessions(totalSessions)
                .totalCoinsCollected(totalCoinsCollected)
                .totalZombiesKilled(totalZombiesKilled)
                .longestSurvivalTime(longestSurvivalTime)
                .unlockedAchievementKeys(player.getPlayerAchievements() != null ?
                        player.getPlayerAchievements().stream()
                                .map(pa -> pa.getAchievement().getAchievementKey())
                                .collect(Collectors.toList()) : null)
                .unlockedPlantKeys(player.getUnlockedPlants() != null ?
                        player.getUnlockedPlants().stream()
                                .map(up -> up.getPlant().getPlantKey())
                                .collect(Collectors.toList()) : null)
                .build();
    }

    public static GameSessionResponse toGameSessionResponse(GameSession session) {
        return GameSessionResponse.builder()
                .sessionId(session.getSessionId())
                .playerId(session.getPlayer().getPlayerId())
                .playerUsername(session.getPlayer().getUsername())
                .timeSurvived(session.getTimeSurvived())
                .zombiesKilled(session.getZombiesKilled())
                .coinsCollected(session.getCoinsCollected())
                .playedAt(session.getPlayedAt())
                .build();
    }

    public static AchievementResponse toAchievementResponse(Achievement achievement) {
        return AchievementResponse.builder()
                .achievementId(achievement.getAchievementId())
                .achievementKey(achievement.getAchievementKey())
                .name(achievement.getName())
                .description(achievement.getDescription())
                .iconPath(achievement.getIconPath())
                .build();
    }

    public static PlayerAchievementResponse toPlayerAchievementResponse(PlayerAchievement playerAchievement) {
        return PlayerAchievementResponse.builder()
                .id(playerAchievement.getId())
                .playerId(playerAchievement.getPlayer().getPlayerId())
                .achievement(toAchievementResponse(playerAchievement.getAchievement()))
                .unlockedAt(playerAchievement.getUnlockedAt())
                .build();
    }

    public static UnlockablePlantResponse toUnlockablePlantResponse(UnlockablePlant plant) {
        return UnlockablePlantResponse.builder()
                .plantId(plant.getPlantId())
                .plantKey(plant.getPlantKey())
                .name(plant.getName())
                .description(plant.getDescription())
                .unlockCost(plant.getUnlockCost())
                .iconPath(plant.getIconPath())
                .build();
    }

    public static PlayerUnlockedPlantResponse toPlayerUnlockedPlantResponse(PlayerUnlockedPlant playerUnlockedPlant) {
        return PlayerUnlockedPlantResponse.builder()
                .id(playerUnlockedPlant.getId())
                .playerId(playerUnlockedPlant.getPlayer().getPlayerId())
                .plant(toUnlockablePlantResponse(playerUnlockedPlant.getPlant()))
                .unlockedAt(playerUnlockedPlant.getUnlockedAt())
                .build();
    }
}
