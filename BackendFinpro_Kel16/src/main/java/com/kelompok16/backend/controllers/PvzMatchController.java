package com.kelompok16.backend.controllers;
import com.kelompok16.backend.model.PvzMatchStat;
import com.kelompok16.backend.model.PvzPlayer;
import com.kelompok16.backend.services.PvzMatchService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.kelompok16.backend.services.PvzPlayerService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/pvz/match")
@CrossOrigin(origins = "*")
public class PvzMatchController {

    @Autowired
    private PvzMatchService matchService;

    @PostMapping
    public ResponseEntity<?> createMatch(@RequestBody PvzMatchStat matchStat){
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(matchService.createMatch(matchStat));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    @GetMapping("/player/{playerId}")
    public ResponseEntity<?> getMatchesByPlayer(@PathVariable UUID playerId){
        return ResponseEntity.ok(matchService.findByPlayer(playerId));
    }

    @GetMapping("/leaderboard")
    public ResponseEntity<?> getLeaderboard(){
        return ResponseEntity.ok(matchService.leaderboardMatches());
    }
}
