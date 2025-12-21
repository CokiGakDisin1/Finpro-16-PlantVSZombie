package com.kelompok16.backend.repository;

import com.kelompok16.backend.model.PlayerUnlockedPlant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlayerUnlockedPlantRepository extends JpaRepository<PlayerUnlockedPlant, Long> {
    
    List<PlayerUnlockedPlant> findByPlayerPlayerId(Long playerId);
    
    List<PlayerUnlockedPlant> findByPlayerUsername(String username);
    
    @Query("SELECT pup FROM PlayerUnlockedPlant pup WHERE pup.player.playerId = :playerId AND pup.plant.plantId = :plantId")
    Optional<PlayerUnlockedPlant> findByPlayerIdAndPlantId(@Param("playerId") Long playerId,
                                                           @Param("plantId") Long plantId);
    
    @Query("SELECT pup FROM PlayerUnlockedPlant pup WHERE pup.player.playerId = :playerId AND pup.plant.plantKey = :plantKey")
    Optional<PlayerUnlockedPlant> findByPlayerIdAndPlantKey(@Param("playerId") Long playerId,
                                                             @Param("plantKey") String plantKey);
    
    boolean existsByPlayerPlayerIdAndPlantPlantId(Long playerId, Long plantId);
    
    boolean existsByPlayerPlayerIdAndPlantPlantKey(Long playerId, String plantKey);
}
