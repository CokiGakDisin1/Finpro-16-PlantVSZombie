package com.kelompok16.backend.services;

import com.kelompok16.backend.model.PvzPlayer;
import com.kelompok16.backend.model.PvzMatchStat;
import com.kelompok16.backend.repository.PvzPlayerRepository;
import com.kelompok16.backend.repository.PvzMatchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public class PvzPlayerService {

    @Autowired
    private PvzPlayerRepository playerRepo;

    public PvzPlayer createPlayer(PvzPlayer p) {
        if (playerRepo.existsByUsername(p.getUsername())) {
            throw new RuntimeException("Username already exists!");
        }
        return playerRepo.save(p);
    }

    public PvzPlayer updateStatsFromMatch(UUID playerId, PvzMatchStat matchStat){
        PvzPlayer p = playerRepo.findById(playerId)
                .orElseThrow(() -> new RuntimeException("Player tidak ditemukan"));

        p.updateHighScore(matchStat.getScore());
        p.updateSurvivalTime(matchStat.getSurvivalTime());
        p.addZombieKilled(matchStat.getZombieKilled());
        p.addSunCollected(matchStat.getSunCollected());
        p.incrementGamesPlayed();

        return playerRepo.save(p);

    }

    public List<PvzPlayer> leaderboardScore(){
        return playerRepo.findAllByOrderByHighScoreDesc();
    }

    public List<PvzPlayer> leaderboardSurvival(){
        return playerRepo.findAllByOrderByLongestSurvivalTimeDesc();

    }

    public List<PvzPlayer> leaderboardZombieKill(){
        return playerRepo.findAllByOrderByTotalZombieKilledDesc();
    }

}

