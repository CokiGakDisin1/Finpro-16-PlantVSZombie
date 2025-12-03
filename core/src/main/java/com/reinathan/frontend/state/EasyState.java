package com.reinathan.frontend.state;

import com.reinathan.frontend.manager.GameManager;

public class EasyState extends DifficultyState {
    @Override
    public void update(float t, GameManager gm) {
        gm.setSpawnRate(4.5f);
    }

    @Override
    public boolean toMedium(float t) { return t > 45; }
}

