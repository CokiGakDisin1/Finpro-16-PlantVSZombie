package com.reinathan.frontend.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class GameOverState extends GameState {

    public GameOverState(GameStateManager gsm) {
        //super(gsm);
    }

    @Override
    public void update(float dt) {
        if (Gdx.input.justTouched()) {
            // go to menu
        }
    }

    @Override
    public void render(SpriteBatch batch) {
        batch.begin();
        // draw GAME OVER + score
        batch.end();
    }

    @Override
    public void dispose() {}
}
