package com.reinathan.frontend.state;

public class EasyState extends DifficultyState {

    @Override
    public void updateDifficulty(float time) {
        // spawn low number of zombies
    }

    @Override
    public boolean shouldChangeToMedium(float time) {
        return time > 60; // 1 minute
    }
}
