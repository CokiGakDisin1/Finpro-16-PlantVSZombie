package com.reinathan.frontend.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class MenuState extends GameState {

    public MenuState(GameStateManager gsm) {
        //super(gsm);
    }

    @Override
    public void update(float dt) {
        // click = play
    }

    @Override
    public void render(SpriteBatch batch) {
        batch.begin();
        // draw menu UI here
        batch.end();
    }

    @Override
    public void dispose() {
        // free menu textures if any
    }
}
