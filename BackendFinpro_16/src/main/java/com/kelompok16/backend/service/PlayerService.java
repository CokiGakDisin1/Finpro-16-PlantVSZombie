package com.kelompok16.backend.service;

import com.kelompok16.backend.dto.request.CreatePlayerRequest;
import com.kelompok16.backend.dto.response.PlayerResponse;
import com.kelompok16.backend.exception.DuplicateResourceException;
import com.kelompok16.backend.exception.NotFoundException;
import com.kelompok16.backend.model.Player;
import com.kelompok16.backend.repository.PlayerRepository;
import com.kelompok16.backend.util.DtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class PlayerService {

    private final PlayerRepository playerRepository;

    public PlayerResponse createPlayer(CreatePlayerRequest request) {
        if (playerRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateResourceException("Player", "username", request.getUsername());
        }

        Player player = Player.builder()
                .username(request.getUsername())
                .build();

        Player savedPlayer = playerRepository.save(player);
        return DtoMapper.toPlayerResponse(savedPlayer);
    }

    @Transactional(readOnly = true)
    public PlayerResponse getPlayerById(Long playerId) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new NotFoundException("Player", "id", playerId));
        return DtoMapper.toPlayerResponse(player);
    }

    @Transactional(readOnly = true)
    public PlayerResponse getPlayerByUsername(String username) {
        Player player = playerRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("Player", "username", username));
        return DtoMapper.toPlayerResponse(player);
    }

    @Transactional(readOnly = true)
    public List<PlayerResponse> getAllPlayers() {
        return playerRepository.findAll().stream()
                .map(DtoMapper::toPlayerResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Player getPlayerEntityById(Long playerId) {
        return playerRepository.findById(playerId)
                .orElseThrow(() -> new NotFoundException("Player", "id", playerId));
    }

    public void deletePlayer(Long playerId) {
        if (!playerRepository.existsById(playerId)) {
            throw new NotFoundException("Player", "id", playerId);
        }
        playerRepository.deleteById(playerId);
    }

    public PlayerResponse updatePlayerCoins(Long playerId, Long amount, String operation) {
        Player player = getPlayerEntityById(playerId);
        
        if ("ADD".equalsIgnoreCase(operation)) {
            player.setCoins(player.getCoins() + amount);
        } else if ("SUBTRACT".equalsIgnoreCase(operation)) {
            if (player.getCoins() < amount) {
                throw new IllegalArgumentException("Insufficient coins");
            }
            player.setCoins(player.getCoins() - amount);
        } else {
            throw new IllegalArgumentException("Operation must be ADD or SUBTRACT");
        }
        
        Player updatedPlayer = playerRepository.save(player);
        return DtoMapper.toPlayerResponse(updatedPlayer);
    }

    public PlayerResponse updatePlayerDiamonds(Long playerId, Long amount, String operation) {
        Player player = getPlayerEntityById(playerId);
        
        if ("ADD".equalsIgnoreCase(operation)) {
            player.setDiamonds(player.getDiamonds() + amount);
        } else if ("SUBTRACT".equalsIgnoreCase(operation)) {
            if (player.getDiamonds() < amount) {
                throw new IllegalArgumentException("Insufficient diamonds");
            }
            player.setDiamonds(player.getDiamonds() - amount);
        } else {
            throw new IllegalArgumentException("Operation must be ADD or SUBTRACT");
        }
        
        Player updatedPlayer = playerRepository.save(player);
        return DtoMapper.toPlayerResponse(updatedPlayer);
    }

    public PlayerResponse updateTotalGamesPlayed(Long playerId, Integer gamesCount) {
        Player player = getPlayerEntityById(playerId);
        player.setTotalGamesPlayed(player.getTotalGamesPlayed() + gamesCount);
        Player updatedPlayer = playerRepository.save(player);
        return DtoMapper.toPlayerResponse(updatedPlayer);
    }
}
