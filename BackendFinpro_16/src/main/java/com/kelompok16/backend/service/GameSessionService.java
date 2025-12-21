package com.kelompok16.backend.service;

import com.kelompok16.backend.dto.request.SubmitGameSessionRequest;
import com.kelompok16.backend.dto.response.GameSessionResponse;
import com.kelompok16.backend.exception.NotFoundException;
import com.kelompok16.backend.model.GameSession;
import com.kelompok16.backend.model.Player;
import com.kelompok16.backend.repository.GameSessionRepository;
import com.kelompok16.backend.util.DtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class GameSessionService {

    private final GameSessionRepository gameSessionRepository;
    private final PlayerService playerService;

    public GameSessionResponse submitGameSession(SubmitGameSessionRequest request) {
        Player player = playerService.getPlayerEntityById(request.getPlayerId());

        GameSession session = GameSession.builder()
                .player(player)
                .timeSurvived(request.getTimeSurvived())
                .zombiesKilled(request.getZombiesKilled())
                .coinsCollected(request.getCoinsCollected())
                .build();

        GameSession savedSession = gameSessionRepository.save(session);
        return DtoMapper.toGameSessionResponse(savedSession);
    }

    @Transactional(readOnly = true)
    public List<GameSessionResponse> getSessionsByPlayerId(Long playerId) {
        playerService.getPlayerEntityById(playerId);
        
        return gameSessionRepository.findByPlayerPlayerIdOrderByPlayedAtDesc(playerId).stream()
                .map(DtoMapper::toGameSessionResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<GameSessionResponse> getSessionsByUsername(String username) {
        return gameSessionRepository.findByPlayerUsernameOrderByPlayedAtDesc(username).stream()
                .map(DtoMapper::toGameSessionResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public GameSessionResponse getSessionById(Long sessionId) {
        GameSession session = gameSessionRepository.findById(sessionId)
                .orElseThrow(() -> new NotFoundException("GameSession", "id", sessionId));
        return DtoMapper.toGameSessionResponse(session);
    }

    @Transactional(readOnly = true)
    public List<GameSessionResponse> getAllSessions() {
        return gameSessionRepository.findAll().stream()
                .map(DtoMapper::toGameSessionResponse)
                .collect(Collectors.toList());
    }
}
