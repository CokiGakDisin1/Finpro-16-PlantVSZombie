package com.reinathan.frontend.state;

public class HardState extends DifficultyState {

    @Override
    public void updateDifficulty(float time) {
        // aggressive spawn
    }

    @Override
    public boolean shouldChangeToExtreme(float time) {
        return time > 180; // 3 minutes
    }
}
