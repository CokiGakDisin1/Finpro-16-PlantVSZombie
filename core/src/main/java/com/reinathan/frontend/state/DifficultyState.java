package com.reinathan.frontend.state;

import com.reinathan.frontend.manager.GameManager;

public abstract class DifficultyState {
    public abstract void update(float time, GameManager gm);
    public boolean toMedium(float t) { return false; }
    public boolean toHard(float t) { return false; }
    public boolean toExtreme(float t) { return false; }
}

