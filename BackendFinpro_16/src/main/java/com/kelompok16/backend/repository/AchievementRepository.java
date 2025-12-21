package com.kelompok16.backend.repository;

import com.kelompok16.backend.model.Achievement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AchievementRepository extends JpaRepository<Achievement, Long> {
    
    Optional<Achievement> findByAchievementKey(String achievementKey);
    
    boolean existsByAchievementKey(String achievementKey);
}
