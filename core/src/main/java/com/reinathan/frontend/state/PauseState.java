package com.reinathan.frontend.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class PauseState extends GameState {
    private BitmapFont font = new BitmapFont();

    public PauseState(GameStateManager gsm) { super(gsm); }

    @Override
    public void update(float dt) {
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            gsm.pop();
        }
    }

    @Override
    public void render(SpriteBatch batch) {
        batch.begin();
        font.draw(batch, "PAUSED", 450, 300);
        batch.end();
    }

    @Override
    public void dispose() {
        font.dispose();
    }
}
