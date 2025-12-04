package com.kelompok16.backend.repository;
import com.kelompok16.backend.model.PvzMatchStat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;
public interface PvzMatchRepository extends JpaRepository<PvzMatchStat,UUID>{
    List<PvzMatchStat> findByPlayerId(UUID playerId);
    List<PvzMatchStat> findAllByOrderByScoreDesc();

}
