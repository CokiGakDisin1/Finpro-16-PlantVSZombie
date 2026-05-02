package com.reinathan.frontend.state;

public class MediumState extends DifficultyState {

    @Override
    public void updateDifficulty(float time) {
        // more zombies, faster
    }

    @Override
    public boolean shouldChangeToHard(float time) {
        return time > 120; // 2 minutes
    }
}
