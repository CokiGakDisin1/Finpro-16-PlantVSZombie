package com.kelompok16.backend.repository;

import com.kelompok16.backend.model.UnlockablePlant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UnlockablePlantRepository extends JpaRepository<UnlockablePlant, Long> {
    
    Optional<UnlockablePlant> findByPlantKey(String plantKey);
    
    boolean existsByPlantKey(String plantKey);
}
