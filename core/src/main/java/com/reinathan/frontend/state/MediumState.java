package com.reinathan.frontend.state;

import com.reinathan.frontend.manager.GameManager;

public class MediumState extends DifficultyState {

    @Override
    public void update(float t, GameManager gm) {
        gm.setSpawnRate(3.0f);
    }

    @Override
    public boolean toHard(float t) { return t > 90; }
}

