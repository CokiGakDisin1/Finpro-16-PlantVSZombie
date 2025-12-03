package com.reinathan.frontend.entity;

import com.badlogic.gdx.graphics.Color;

public class Runner extends Zombie{
    public Runner(float startY){
        super(50,40f, Color.PINK);
        this.x = 900;
        this.y = startY;
    }
}
