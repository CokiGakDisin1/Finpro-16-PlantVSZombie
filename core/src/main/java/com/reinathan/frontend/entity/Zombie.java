package com.reinathan.frontend.entity;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public abstract class Zombie {
    public float x,y;
    public int health;
    public float speed;
    public int maxHealth;
    public float baseSpeed;
    public Color color;

    public Zombie(int hp, float spd, Color c){
        this.health = hp;
        this.maxHealth = hp;
        this.baseSpeed = spd;
        this.speed = spd;
        this.color = c;
    }

    public void update(float dt) {
        x -= speed * dt;
    }

    public void render(ShapeRenderer sr){
        sr.setColor(color);
        sr.rect(x,y,64,64);

    }
    public boolean isDead(){ return health <=0; }

    public void reset(){
        this.health = maxHealth;
        this.speed = baseSpeed;
        this.x = 900;
    }
}
