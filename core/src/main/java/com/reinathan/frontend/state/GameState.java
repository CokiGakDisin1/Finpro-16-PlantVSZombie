package com.reinathan.frontend.state;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public abstract class GameState {

    protected GameStateManager gsm;

    public GameState(GameStateManager gsm){
        this.gsm = gsm;
    }

    public abstract void update(float dt); // dt = delta time
    public abstract void render(SpriteBatch batch);
    public abstract void dispose();
}
