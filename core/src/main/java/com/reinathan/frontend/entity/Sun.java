package com.reinathan.frontend.entity;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class Sun {
    public float x,y;
    public float fallspeed = 40;
    public boolean collected = false;

    public Sun(float x, float y){
        this.x = x;
        this.y = y;
    }

    public void update(float dt){
        y -= fallspeed * dt;
    }

    public void render(ShapeRenderer sr){
        sr.setColor(Color.GOLD);
        sr.circle(x,y,12);
    }
}
