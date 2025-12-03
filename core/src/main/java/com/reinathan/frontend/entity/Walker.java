package com.reinathan.frontend.entity;

import com.badlogic.gdx.graphics.Color;

public class Walker extends Zombie{
    public Walker (float startY){
        super(60,20f, Color.RED);
        this.x = 900;
        this.y = startY;
    }
}
