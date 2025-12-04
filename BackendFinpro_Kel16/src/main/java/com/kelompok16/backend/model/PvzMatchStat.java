package com.kelompok16.backend.model;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table (name = "PVZ_Matches")
public class PvzMatchStat {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "match_id")
    private UUID matchId;

    @Column(name = "player_id", nullable = false)
    private UUID playerId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id", insertable = false, updatable = false)
    private PvzPlayer player;

    private Integer score;
    private Integer survivalTime;
    private Integer zombieKilled;
    private Integer sunCollected;

    @CreationTimestamp
    private LocalDateTime createdAt;

    public PvzMatchStat(){

    }

    public PvzMatchStat(UUID playerId, Integer score, Integer survivalTime, Integer zombieKilled, Integer sunCollected){
        this.playerId = playerId;
        this.score = score;
        this.survivalTime = survivalTime;
        this.zombieKilled = zombieKilled;
        this.sunCollected = sunCollected;
    }


    public UUID getMatchId() {
        return matchId;
    }

    public void setMatchId(UUID matchId) {
        this.matchId = matchId;
    }

    public UUID getPlayerId() {
        return playerId;
    }

    public void setPlayerId(UUID playerId) {
        this.playerId = playerId;
    }

    public PvzPlayer getPlayer() {
        return player;
    }

    public void setPlayer(PvzPlayer player) {
        this.player = player;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public Integer getSurvivalTime() {
        return survivalTime;
    }

    public void setSurvivalTime(Integer survivalTime) {
        this.survivalTime = survivalTime;
    }

    public Integer getZombieKilled() {
        return zombieKilled;
    }

    public void setZombieKilled(Integer zombieKilled) {
        this.zombieKilled = zombieKilled;
    }

    public Integer getSunCollected() {
        return sunCollected;
    }

    public void setSunCollected(Integer sunCollected) {
        this.sunCollected = sunCollected;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
