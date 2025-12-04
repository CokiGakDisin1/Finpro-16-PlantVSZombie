package com.kelompok16.backend.controllers;
import com.kelompok16.backend.model.PvzPlayer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.kelompok16.backend.services.PvzPlayerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pvz/player")
@CrossOrigin(origins = "*")
public class PvzPlayerController {
    @Autowired
    private PvzPlayerService playerService;

    @PostMapping
    public ResponseEntity<?> createPlayer(@RequestBody PvzPlayer p){
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(playerService.createPlayer(p));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("{\"error\":\"" + e.getMessage() + "\"}");

        }
    }

    @GetMapping("/leaderboard/score")
    public ResponseEntity<?> getLeaderboardScore(){
        return ResponseEntity.ok(playerService.leaderboardScore());
    }

    @GetMapping("/leaderboard/survival")
    public ResponseEntity<?> getLeaderboardSurvival(){
        return ResponseEntity.ok(playerService.leaderboardSurvival());
    }

    @GetMapping("/leaderboard/zombie")
    public ResponseEntity<?> getLeaderboardZombie(){
        return ResponseEntity.ok(playerService.leaderboardZombieKill());
    }

}
