package com.kelompok16.backend.service;

import com.kelompok16.backend.dto.request.UnlockAchievementRequest;
import com.kelompok16.backend.dto.response.AchievementResponse;
import com.kelompok16.backend.dto.response.PlayerAchievementResponse;
import com.kelompok16.backend.exception.DuplicateResourceException;
import com.kelompok16.backend.exception.NotFoundException;
import com.kelompok16.backend.model.Achievement;
import com.kelompok16.backend.model.Player;
import com.kelompok16.backend.model.PlayerAchievement;
import com.kelompok16.backend.repository.AchievementRepository;
import com.kelompok16.backend.repository.PlayerAchievementRepository;
import com.kelompok16.backend.util.DtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AchievementService {

    private final AchievementRepository achievementRepository;
    private final PlayerAchievementRepository playerAchievementRepository;
    private final PlayerService playerService;

    @Transactional(readOnly = true)
    public List<AchievementResponse> getAllAchievements() {
        return achievementRepository.findAll().stream()
                .map(DtoMapper::toAchievementResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public AchievementResponse getAchievementByKey(String achievementKey) {
        Achievement achievement = achievementRepository.findByAchievementKey(achievementKey)
                .orElseThrow(() -> new NotFoundException("Achievement", "key", achievementKey));
        return DtoMapper.toAchievementResponse(achievement);
    }

    @Transactional(readOnly = true)
    public AchievementResponse getAchievementById(Long achievementId) {
        Achievement achievement = achievementRepository.findById(achievementId)
                .orElseThrow(() -> new NotFoundException("Achievement", "id", achievementId));
        return DtoMapper.toAchievementResponse(achievement);
    }

    public PlayerAchievementResponse unlockAchievement(UnlockAchievementRequest request) {
        Player player = playerService.getPlayerEntityById(request.getPlayerId());
        
        Achievement achievement = achievementRepository.findByAchievementKey(request.getAchievementKey())
                .orElseThrow(() -> new NotFoundException("Achievement", "key", request.getAchievementKey()));

        if (playerAchievementRepository.existsByPlayerPlayerIdAndAchievementAchievementKey(
                request.getPlayerId(), request.getAchievementKey())) {
            throw new DuplicateResourceException("Player has already unlocked achievement: " + request.getAchievementKey());
        }

        PlayerAchievement playerAchievement = PlayerAchievement.builder()
                .player(player)
                .achievement(achievement)
                .build();

        PlayerAchievement saved = playerAchievementRepository.save(playerAchievement);
        return DtoMapper.toPlayerAchievementResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<PlayerAchievementResponse> getPlayerAchievements(Long playerId) {
        playerService.getPlayerEntityById(playerId);
        
        return playerAchievementRepository.findByPlayerPlayerId(playerId).stream()
                .map(DtoMapper::toPlayerAchievementResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<AchievementResponse> getUnlockedAchievementsForPlayer(Long playerId) {
        playerService.getPlayerEntityById(playerId);
        
        return playerAchievementRepository.findByPlayerPlayerId(playerId).stream()
                .map(pa -> DtoMapper.toAchievementResponse(pa.getAchievement()))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public boolean isAchievementUnlocked(Long playerId, String achievementKey) {
        return playerAchievementRepository.existsByPlayerPlayerIdAndAchievementAchievementKey(playerId, achievementKey);
    }
}
