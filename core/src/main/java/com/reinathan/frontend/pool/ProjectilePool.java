package com.reinathan.frontend.pool;

import com.reinathan.frontend.entity.Projectile;

public class ProjectilePool extends ObjectPool<Projectile> {

    protected Projectile create(){
        return new Projectile();
    }

    protected void reset(Projectile p){
        p.active = true;
    }
}
