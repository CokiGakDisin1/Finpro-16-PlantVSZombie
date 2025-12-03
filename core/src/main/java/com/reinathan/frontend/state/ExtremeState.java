package com.reinathan.frontend.state;

import com.reinathan.frontend.manager.GameManager;

public class ExtremeState extends DifficultyState {
        @Override
        public void update(float t, GameManager gm) {
            gm.setSpawnRate(1.0f);
        }
    }

