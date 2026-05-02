package com.reinathan.frontend.Observer;

import java.util.ArrayList;
import java.util.List;

public class GameLevelSubject implements Subject {
    private List<Observer> observers;

    private int currentScore;
    private int currentSun;
    private float timeElapsed;
    private int zombiesKilled;
    private boolean isDangerZoneActive;

    public GameLevelSubject() {
        this.observers = new ArrayList<>();
        this.currentScore = 0;
        this.currentSun = 50;
        this.timeElapsed = 0;
        this.zombiesKilled = 0;
        this.isDangerZoneActive = false;
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(EventType event, Object... params) {
        for (Observer observer : observers) {
            observer.onNotify(event, params);
        }
    }

    public void updateTime(float delta) {
        timeElapsed += delta;
        notifyObservers(EventType.TIME_UPDATED, timeElapsed);
        checkAchievements();
    }

    public void addScore(int points) {
        currentScore += points;
        notifyObservers(EventType.SCORE_UPDATED, currentScore);
    }

    public void incrementZombieKill() {
        zombiesKilled++;
        addScore(100);
        checkAchievements();
    }

    public boolean purchasePlant(int cost, int gridX, int gridY) {
        if (currentSun >= cost) {
            currentSun -= cost;
            notifyObservers(EventType.SUN_UPDATED, currentSun);
            notifyObservers(EventType.PLANT_PLACED, gridX, gridY);
            return true;
        }
        return false;
    }

    public void collectSun(int amount) {
        currentSun += amount;
        notifyObservers(EventType.SUN_UPDATED, currentSun);
    }

    public void removePlant(int gridX, int gridY) {
        notifyObservers(EventType.PLANT_REMOVED, gridX, gridY);
    }

    public void checkZombiePosition(float zombieX) {
        float dangerLineX = 200f;

        if (zombieX <= dangerLineX && !isDangerZoneActive) {
            isDangerZoneActive = true;
            notifyObservers(EventType.DANGER_ZONE_ENTERED);
        } else if (zombieX > dangerLineX && isDangerZoneActive) {
            isDangerZoneActive = false;
            notifyObservers(EventType.DANGER_ZONE_EXITED);
        }
    }

    public void applyDamageToUnit(Object unit, int damage, int currentHealth) {
        int newHealth = currentHealth - damage;
        notifyObservers(EventType.UNIT_DAMAGED, unit, newHealth);

        if (newHealth <= 0) {
            notifyObservers(EventType.UNIT_DIED, unit);
        }
    }

    private void checkAchievements() {
        if (timeElapsed >= 600) {
            notifyObservers(EventType.ACHIEVEMENT_UNLOCKED, "SURVIVOR_10_MIN");
        }
        if (zombiesKilled >= 1000) {
            notifyObservers(EventType.ACHIEVEMENT_UNLOCKED, "ZOMBIE_SLAYER");
        }
    }
}
