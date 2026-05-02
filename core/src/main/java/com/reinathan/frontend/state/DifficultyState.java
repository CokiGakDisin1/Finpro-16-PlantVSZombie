package com.reinathan.frontend.state;

public abstract class DifficultyState {

    public abstract void updateDifficulty(float time); // adjust spawn rate etc.

    public boolean shouldChangeToMedium(float time) { return false; }
    public boolean shouldChangeToHard(float time)   { return false; }
    public boolean shouldChangeToExtreme(float time){ return false; }
}
