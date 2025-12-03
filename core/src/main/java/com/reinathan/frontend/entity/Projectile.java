package com.reinathan.frontend.entity;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class Projectile {
    public float x,y;
    public float speed = 200;
    public boolean active = true;

    public void update (float dt){
        x += speed * dt;
        if(x > 1200) active = false;

    }

    public void render(ShapeRenderer sr){
        sr.setColor(Color.LIME);
        sr.circle(x,y,8);
    }
}
