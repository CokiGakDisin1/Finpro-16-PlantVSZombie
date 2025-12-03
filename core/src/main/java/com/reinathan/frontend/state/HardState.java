package com.reinathan.frontend.state;

import com.reinathan.frontend.manager.GameManager;



public class HardState extends DifficultyState {
        @Override
        public void update(float t, GameManager gm) {
            gm.setSpawnRate(2.0f);
        }

        @Override
        public boolean toExtreme(float t) { return t > 150; }
    }

