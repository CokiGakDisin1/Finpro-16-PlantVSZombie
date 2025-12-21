package com.kelompok16.backend.repository;

import com.kelompok16.backend.model.GameSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GameSessionRepository extends JpaRepository<GameSession, Long> {
    
    List<GameSession> findByPlayerPlayerIdOrderByPlayedAtDesc(Long playerId);
    
    List<GameSession> findByPlayerUsernameOrderByPlayedAtDesc(String username);
}
