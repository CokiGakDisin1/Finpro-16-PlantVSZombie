package com.reinathan.frontend.state;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public abstract class GameState {

    // protected variable gsm

    //inisialisasi

    public abstract void update(float dt); // dt = delta time
    public abstract void render(SpriteBatch batch);
    public abstract void dispose();
}
