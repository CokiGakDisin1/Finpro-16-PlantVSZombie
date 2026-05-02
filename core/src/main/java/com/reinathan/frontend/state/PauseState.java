package com.reinathan.frontend.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class PauseState extends GameState {

    public PauseState(GameStateManager gsm) {
        //super(gsm);
    }

    @Override
    public void update(float dt) {
        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.SPACE)) {
            // return to PlayState
        }
    }

    @Override
    public void render(SpriteBatch batch) {
        batch.begin();
        // draw transparent overlay text "PAUSED"
        batch.end();
    }

    @Override
    public void dispose() {}
}
