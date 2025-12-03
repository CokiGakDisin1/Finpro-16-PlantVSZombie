package com.reinathan.frontend.strategy;
import com.reinathan.frontend.entity.Plant;
import com.reinathan.frontend.manager.GameManager;

public class StraightShot implements AttackStrategy {
    private float reload = 0;

    @Override
    public void attack(Plant plant) {
        reload += GameManager.getInstance().dt;

        if (reload >= 1.0f) {
            GameManager.getInstance().spawnProjectile(plant.gridX, plant.gridY);
            reload = 0;
        }
    }
}
