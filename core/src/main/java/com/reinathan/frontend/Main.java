package com.reinathan.frontend;
import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.reinathan.frontend.state.GameStateManager;
import com.reinathan.frontend.state.PlayState;

public class Main extends ApplicationAdapter {
    GameStateManager gsm;
    SpriteBatch batch;

    @Override
    public void create() {
        batch = new SpriteBatch();
        gsm = GameStateManager.getInstance();
        gsm.push(new PlayState(gsm));
    }

    @Override
    public void render() {
        ScreenUtils.clear(0, 0.3f, 0, 1);
        gsm.update(Gdx.graphics.getDeltaTime());
        gsm.render(batch);
    }
}
