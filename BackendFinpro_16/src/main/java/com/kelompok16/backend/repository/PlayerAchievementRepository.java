package com.kelompok16.backend.repository;

import com.kelompok16.backend.model.PlayerAchievement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlayerAchievementRepository extends JpaRepository<PlayerAchievement, Long> {
    
    List<PlayerAchievement> findByPlayerPlayerId(Long playerId);
    
    List<PlayerAchievement> findByPlayerUsername(String username);
    
    @Query("SELECT pa FROM PlayerAchievement pa WHERE pa.player.playerId = :playerId AND pa.achievement.achievementId = :achievementId")
    Optional<PlayerAchievement> findByPlayerIdAndAchievementId(@Param("playerId") Long playerId, 
                                                                @Param("achievementId") Long achievementId);
    
    @Query("SELECT pa FROM PlayerAchievement pa WHERE pa.player.playerId = :playerId AND pa.achievement.achievementKey = :achievementKey")
    Optional<PlayerAchievement> findByPlayerIdAndAchievementKey(@Param("playerId") Long playerId,
                                                                 @Param("achievementKey") String achievementKey);
    
    boolean existsByPlayerPlayerIdAndAchievementAchievementId(Long playerId, Long achievementId);
    
    boolean existsByPlayerPlayerIdAndAchievementAchievementKey(Long playerId, String achievementKey);
}
