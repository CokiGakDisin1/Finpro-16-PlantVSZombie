package com.reinathan.frontend.entity;

import com.badlogic.gdx.graphics.Color;
import com.reinathan.frontend.manager.GameManager;

public class Sunflower extends Plant{
    private float timer;

    public Sunflower(){
        super(2, Color.YELLOW);
    }

    public void update(float dt){
        timer += dt;

        if(timer >= 5f) {
            GameManager.getInstance().spawnSun(gridX, gridY);
            timer = 0;
        }
    }
}
