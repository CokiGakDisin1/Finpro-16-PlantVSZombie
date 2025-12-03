package com.reinathan.frontend.pool;

import com.reinathan.frontend.entity.Zombie;
import com.reinathan.frontend.factory.ZombieFactory;

public class ZombiePool extends ObjectPool <Zombie> {

    private String type;

    public ZombiePool(String type){
        this.type = type;
    }

    @Override
    protected Zombie create() {
        return ZombieFactory.createZombie(type);
    }

    @Override
    protected void reset(Zombie obj) {
        obj.health = obj.maxHealth;
        obj.x = 900;
    }
}
