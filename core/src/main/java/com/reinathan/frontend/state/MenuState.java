package com.reinathan.frontend.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class MenuState extends GameState {
    private BitmapFont font = new BitmapFont();

    public MenuState(GameStateManager gsm) { super(gsm); }

    @Override
    public void update(float dt) {
        if (Gdx.input.justTouched()) gsm.set(new PlayState(gsm));
    }

    @Override
    public void render(SpriteBatch batch) {
        batch.begin();
        font.draw(batch, "TAP TO START", 400, 300);
        batch.end();
    }

    @Override
    public void dispose() {
        font.dispose();
    }
}

