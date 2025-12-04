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

public class PvzMatchService {

    @Autowired
    private PvzMatchRepository matchRepo;

    @Autowired
    private PvzPlayerService playerService;

    @Autowired
    private PvzPlayerRepository playerRepo;

    public PvzMatchStat createMatch(PvzMatchStat matchStat) {

        if (!playerRepo.existsById(matchStat.getPlayerId())) {
            throw new RuntimeException("Player tidak ditemukan");

        }

        PvzMatchStat saved = matchRepo.save(matchStat);
        playerService.updateStatsFromMatch(matchStat.getPlayerId(), saved);
        return saved;
    }

    public List<PvzMatchStat> findByPlayer(UUID playerId){
        return matchRepo.findByPlayerId(playerId);
    }

    public List<PvzMatchStat> leaderboardMatches() {
        return matchRepo.findAllByOrderByScoreDesc();
    }
}
