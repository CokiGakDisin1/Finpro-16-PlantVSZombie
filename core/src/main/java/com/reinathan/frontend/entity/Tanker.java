package com.reinathan.frontend.entity;

import com.badlogic.gdx.graphics.Color;

public class Tanker extends Zombie {
    public Tanker(float startY){
        super(300,10f, Color.ORANGE);
        this.x = 900;
        this.y = startY;

    }
}
