package com.reinathan.frontend.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.reinathan.frontend.entity.*;
import com.reinathan.frontend.grid.GridMap;
import com.reinathan.frontend.manager.GameManager;

public class PlayState extends GameState {

    ShapeRenderer sr = new ShapeRenderer();
    GameManager gm = GameManager.getInstance();

    float spawnTimer = 0;
    float timeSurvived = 0;

    DifficultyState diff = new EasyState();

    public PlayState(GameStateManager gsm) {
        super(gsm);
    }

    @Override
    public void update(float dt) {
        timeSurvived += dt;

        gm.update(dt);

        diff.update(timeSurvived, gm);

        if (diff.toMedium(timeSurvived)) diff = new MediumState();
        if (diff.toHard(timeSurvived)) diff = new HardState();
        if (diff.toExtreme(timeSurvived)) diff = new ExtremeState();

        spawnTimer += dt;
        if (spawnTimer >= gm.spawnRate) {
            gm.spawnZombie();
            spawnTimer = 0;
        }

        handleInput();
    }

    private void handleInput() {
        if (Gdx.input.justTouched()) {
            int gx = Gdx.input.getX() / 64;
            int gy = (400 - Gdx.input.getY()) / 64;

            if (gm.grid.isEmpty(gx, gy) && gm.sunPoints >= 50) {
                Plant p = new Sunflower();
                p.gridX = gx;
                p.gridY = gy;

                gm.grid.placePlant(p, gx, gy);
                gm.plants.add(p);

                gm.sunPoints -= 50;
            }
        }
    }

    @Override
    public void render(SpriteBatch batch) {

        sr.begin(ShapeRenderer.ShapeType.Filled);


        for (int y = 0; y < 6; y++)
            for (int x = 0; x < 12; x++) {
                sr.setColor(Color.FOREST);
                sr.rect(x * 64, y * 64, 64, 64);
            }

        // draw entities
        for (Plant p : gm.plants) p.render(sr);
        for (Zombie z : gm.zombies) z.render(sr);
        for (Projectile p : gm.projectiles) p.render(sr);
        for (Sun s : gm.suns) s.render(sr);

        sr.end();
    }

    @Override
    public void dispose() {
        sr.dispose();
    }
}
