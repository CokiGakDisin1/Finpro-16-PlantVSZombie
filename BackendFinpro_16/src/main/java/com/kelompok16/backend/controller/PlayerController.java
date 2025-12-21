package com.kelompok16.backend.controller;

import com.kelompok16.backend.dto.request.CreatePlayerRequest;
import com.kelompok16.backend.dto.response.ApiResponse;
import com.kelompok16.backend.dto.response.PlayerResponse;
import com.kelompok16.backend.service.PlayerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/players")
@RequiredArgsConstructor
public class PlayerController {

    private final PlayerService playerService;

    /**
     * Create a new player (register)
     * POST /api/players
     */
    @PostMapping
    public ResponseEntity<ApiResponse<PlayerResponse>> createPlayer(
            @Valid @RequestBody CreatePlayerRequest request) {
        PlayerResponse player = playerService.createPlayer(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Player created successfully", player));
    }

    /**
     * Get player by ID
     * GET /api/players/{playerId}
     */
    @GetMapping("/{playerId}")
    public ResponseEntity<ApiResponse<PlayerResponse>> getPlayerById(@PathVariable Long playerId) {
        PlayerResponse player = playerService.getPlayerById(playerId);
        return ResponseEntity.ok(ApiResponse.success(player));
    }

    /**
     * Get player by username
     * GET /api/players/username/{username}
     */
    @GetMapping("/username/{username}")
    public ResponseEntity<ApiResponse<PlayerResponse>> getPlayerByUsername(@PathVariable String username) {
        PlayerResponse player = playerService.getPlayerByUsername(username);
        return ResponseEntity.ok(ApiResponse.success(player));
    }

    /**
     * Get all players
     * GET /api/players
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<PlayerResponse>>> getAllPlayers() {
        List<PlayerResponse> players = playerService.getAllPlayers();
        return ResponseEntity.ok(ApiResponse.success(players));
    }

    /**
     * Delete a player
     * DELETE /api/players/{playerId}
     */
    @DeleteMapping("/{playerId}")
    public ResponseEntity<ApiResponse<Void>> deletePlayer(@PathVariable Long playerId) {
        playerService.deletePlayer(playerId);
        return ResponseEntity.ok(ApiResponse.success("Player deleted successfully", null));
    }

    /**
     * Update player coins (add or subtract)
     * PUT /api/players/{playerId}/coins
     */
    @PutMapping("/{playerId}/coins")
    public ResponseEntity<ApiResponse<PlayerResponse>> updateCoins(
            @PathVariable Long playerId,
            @RequestParam Long amount,
            @RequestParam String operation) {
        PlayerResponse player = playerService.updatePlayerCoins(playerId, amount, operation);
        return ResponseEntity.ok(ApiResponse.success("Coins updated successfully", player));
    }

    /**
     * Update player diamonds (add or subtract)
     * PUT /api/players/{playerId}/diamonds
     */
    @PutMapping("/{playerId}/diamonds")
    public ResponseEntity<ApiResponse<PlayerResponse>> updateDiamonds(
            @PathVariable Long playerId,
            @RequestParam Long amount,
            @RequestParam String operation) {
        PlayerResponse player = playerService.updatePlayerDiamonds(playerId, amount, operation);
        return ResponseEntity.ok(ApiResponse.success("Diamonds updated successfully", player));
    }

    /**
     * Increment total games played
     * PUT /api/players/{playerId}/games-played
     */
    @PutMapping("/{playerId}/games-played")
    public ResponseEntity<ApiResponse<PlayerResponse>> incrementGamesPlayed(
            @PathVariable Long playerId,
            @RequestParam(defaultValue = "1") Integer count) {
        PlayerResponse player = playerService.updateTotalGamesPlayed(playerId, count);
        return ResponseEntity.ok(ApiResponse.success("Games played count updated", player));
    }
}
