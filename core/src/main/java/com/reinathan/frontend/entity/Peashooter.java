package com.reinathan.frontend.entity;

import com.badlogic.gdx.graphics.Color;
import com.reinathan.frontend.strategy.StraightShot;

public class Peashooter extends Plant {

    public StraightShot attack = new StraightShot();

    public Peashooter() {
        super(3, Color.GREEN);
    }

    @Override
    public void update(float dt) {
        attack.attack(this);
    }
}
