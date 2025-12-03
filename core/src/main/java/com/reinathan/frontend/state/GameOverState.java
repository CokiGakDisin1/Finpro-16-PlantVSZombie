package com.reinathan.frontend.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.awt.*;

public class GameOverState extends GameState {

    private BitmapFont font = new BitmapFont();
    public GameOverState(GameStateManager gsm) {
        super(gsm);
    }

    @Override
    public void update(float dt) {
        if (Gdx.input.justTouched())
            gsm.set(new MenuState(gsm));

    }

    @Override
    public void render(SpriteBatch batch) {
        batch.begin();
        font.draw(batch, "GAME OVER", 450, 300);
        font.draw(batch, "Tap to Restart", 450, 250);
        batch.end();
    }

    @Override
    public void dispose() {
        font.dispose();
    }
}
