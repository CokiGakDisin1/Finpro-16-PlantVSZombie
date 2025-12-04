package com.kelompok16.backend.repository;
import com.kelompok16.backend.model.PvzPlayer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
import java.util.Optional;
import java.util.List;

public interface PvzPlayerRepository extends  JpaRepository<PvzPlayer,UUID>{

    Optional<PvzPlayer> findByUsername(String username);
    boolean existsByUsername(String username);
    List<PvzPlayer> findAllByOrderByHighScoreDesc();
    List<PvzPlayer> findAllByOrderByLongestSurvivalTimeDesc();
    List<PvzPlayer> findAllByOrderByTotalZombieKilledDesc();


}
