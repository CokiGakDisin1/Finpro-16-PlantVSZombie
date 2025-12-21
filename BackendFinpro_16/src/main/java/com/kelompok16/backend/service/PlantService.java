package com.kelompok16.backend.service;

import com.kelompok16.backend.dto.request.UnlockPlantRequest;
import com.kelompok16.backend.dto.response.PlayerUnlockedPlantResponse;
import com.kelompok16.backend.dto.response.UnlockablePlantResponse;
import com.kelompok16.backend.exception.DuplicateResourceException;
import com.kelompok16.backend.exception.NotFoundException;
import com.kelompok16.backend.model.Player;
import com.kelompok16.backend.model.PlayerUnlockedPlant;
import com.kelompok16.backend.model.UnlockablePlant;
import com.kelompok16.backend.repository.PlayerUnlockedPlantRepository;
import com.kelompok16.backend.repository.UnlockablePlantRepository;
import com.kelompok16.backend.util.DtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class PlantService {

    private final UnlockablePlantRepository unlockablePlantRepository;
    private final PlayerUnlockedPlantRepository playerUnlockedPlantRepository;
    private final PlayerService playerService;

    @Transactional(readOnly = true)
    public List<UnlockablePlantResponse> getAllUnlockablePlants() {
        return unlockablePlantRepository.findAll().stream()
                .map(DtoMapper::toUnlockablePlantResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public UnlockablePlantResponse getPlantByKey(String plantKey) {
        UnlockablePlant plant = unlockablePlantRepository.findByPlantKey(plantKey)
                .orElseThrow(() -> new NotFoundException("UnlockablePlant", "key", plantKey));
        return DtoMapper.toUnlockablePlantResponse(plant);
    }

    @Transactional(readOnly = true)
    public UnlockablePlantResponse getPlantById(Long plantId) {
        UnlockablePlant plant = unlockablePlantRepository.findById(plantId)
                .orElseThrow(() -> new NotFoundException("UnlockablePlant", "id", plantId));
        return DtoMapper.toUnlockablePlantResponse(plant);
    }

    public PlayerUnlockedPlantResponse unlockPlant(UnlockPlantRequest request) {
        Player player = playerService.getPlayerEntityById(request.getPlayerId());
        
        UnlockablePlant plant = unlockablePlantRepository.findByPlantKey(request.getPlantKey())
                .orElseThrow(() -> new NotFoundException("UnlockablePlant", "key", request.getPlantKey()));

        if (playerUnlockedPlantRepository.existsByPlayerPlayerIdAndPlantPlantKey(
                request.getPlayerId(), request.getPlantKey())) {
            throw new DuplicateResourceException("Player has already unlocked plant: " + request.getPlantKey());
        }

        PlayerUnlockedPlant playerUnlockedPlant = PlayerUnlockedPlant.builder()
                .player(player)
                .plant(plant)
                .build();

        PlayerUnlockedPlant saved = playerUnlockedPlantRepository.save(playerUnlockedPlant);
        return DtoMapper.toPlayerUnlockedPlantResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<PlayerUnlockedPlantResponse> getPlayerUnlockedPlants(Long playerId) {
        playerService.getPlayerEntityById(playerId);
        
        return playerUnlockedPlantRepository.findByPlayerPlayerId(playerId).stream()
                .map(DtoMapper::toPlayerUnlockedPlantResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<UnlockablePlantResponse> getUnlockedPlantsForPlayer(Long playerId) {
        playerService.getPlayerEntityById(playerId);
        
        return playerUnlockedPlantRepository.findByPlayerPlayerId(playerId).stream()
                .map(pup -> DtoMapper.toUnlockablePlantResponse(pup.getPlant()))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public boolean isPlantUnlocked(Long playerId, String plantKey) {
        return playerUnlockedPlantRepository.existsByPlayerPlayerIdAndPlantPlantKey(playerId, plantKey);
    }
}
