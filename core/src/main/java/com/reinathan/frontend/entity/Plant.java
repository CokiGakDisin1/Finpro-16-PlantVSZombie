package com.reinathan.frontend.entity;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.reinathan.frontend.strategy.AttackStrategy;

public abstract class Plant {
    public int gridX, gridY;
    public int health = 3;
    public int maxHealth = 3;
    public Color color;

    public AttackStrategy attackStrategy;

    public Plant(int hp, Color c){
        this.health = hp;
        this.maxHealth = hp;
        this.color = c;
    }

    public void update(float dt){
        if (attackStrategy != null) attackStrategy.attack(this);
    }
    public void render(ShapeRenderer sr){
        sr.setColor(color);
        sr.rect(gridX * 64, gridY * 64, 64,64);
    }

    public boolean isDead() {
        return health <= 0;
    }
}
