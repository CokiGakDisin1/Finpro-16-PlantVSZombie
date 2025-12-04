package com.kelompok16.backend.model;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "PVZBeta_Players")
public class PvzPlayer {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "player_id")
    private UUID playerId;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(name = "high_score")
    private Integer highScore = 0;

    @Column(name = "longest_survival")
    private Integer longestSurvivalTime = 0;

    @Column(name = "total_zombie_killed")
    private Integer totalZombieKilled = 0;

    @Column(name = "total_sun_collected")
    private Integer totalSunCollected = 0;

    @Column(name = "total_games_played")
    private Integer totalGamesPlayed = 0;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    public PvzPlayer(){}

    public PvzPlayer(String username){
        this.username = username;
    }

    public UUID getPlayerId() { return playerId; }
    public String getUsername() { return username; }

    public void setUsername(String username) { this.username = username; }

    public Integer getHighScore() { return highScore; }
    public void updateHighScore(Integer score) {
        if (score > this.highScore) this.highScore = score;
    }

    public Integer getLongestSurvivalTime() { return longestSurvivalTime; }
    public void updateSurvivalTime(Integer time) {
        if (time > this.longestSurvivalTime) this.longestSurvivalTime = time;
    }

    public Integer getTotalZombieKilled() { return totalZombieKilled; }
    public void addZombieKilled(Integer count) { this.totalZombieKilled += count; }

    public Integer getTotalSunCollected() { return totalSunCollected; }
    public void addSunCollected(Integer sun) { this.totalSunCollected += sun; }

    public Integer getTotalGamesPlayed() { return totalGamesPlayed; }
    public void incrementGamesPlayed() { this.totalGamesPlayed++; }

    public LocalDateTime getCreatedAt() { return createdAt; }


}
