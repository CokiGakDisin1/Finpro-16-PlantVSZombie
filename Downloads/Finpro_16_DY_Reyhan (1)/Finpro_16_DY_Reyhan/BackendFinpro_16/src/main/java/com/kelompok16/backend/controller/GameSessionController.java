package com.kelompok16.backend.controller;

import com.kelompok16.backend.dto.request.SubmitGameSessionRequest;
import com.kelompok16.backend.dto.response.ApiResponse;
import com.kelompok16.backend.dto.response.GameSessionResponse;
import com.kelompok16.backend.service.GameSessionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sessions")
@RequiredArgsConstructor
public class GameSessionController {

    private final GameSessionService gameSessionService;

    /**
     * Submit a game session result for a player
     * POST /api/sessions
     */
    @PostMapping
    public ResponseEntity<ApiResponse<GameSessionResponse>> submitGameSession(
            @Valid @RequestBody SubmitGameSessionRequest request) {
        GameSessionResponse session = gameSessionService.submitGameSession(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Game session recorded successfully", session));
    }

    /**
     * Get session by ID
     * GET /api/sessions/{sessionId}
     */
    @GetMapping("/{sessionId}")
    public ResponseEntity<ApiResponse<GameSessionResponse>> getSessionById(@PathVariable Long sessionId) {
        GameSessionResponse session = gameSessionService.getSessionById(sessionId);
        return ResponseEntity.ok(ApiResponse.success(session));
    }

    /**
     * Get all sessions for a player by player ID
     * GET /api/sessions/player/{playerId}
     */
    @GetMapping("/player/{playerId}")
    public ResponseEntity<ApiResponse<List<GameSessionResponse>>> getSessionsByPlayerId(
            @PathVariable Long playerId) {
        List<GameSessionResponse> sessions = gameSessionService.getSessionsByPlayerId(playerId);
        return ResponseEntity.ok(ApiResponse.success(sessions));
    }

    /**
     * Get all sessions for a player by username
     * GET /api/sessions/player/username/{username}
     */
    @GetMapping("/player/username/{username}")
    public ResponseEntity<ApiResponse<List<GameSessionResponse>>> getSessionsByUsername(
            @PathVariable String username) {
        List<GameSessionResponse> sessions = gameSessionService.getSessionsByUsername(username);
        return ResponseEntity.ok(ApiResponse.success(sessions));
    }

    /**
     * Get all sessions
     * GET /api/sessions
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<GameSessionResponse>>> getAllSessions() {
        List<GameSessionResponse> sessions = gameSessionService.getAllSessions();
        return ResponseEntity.ok(ApiResponse.success(sessions));
    }
}
