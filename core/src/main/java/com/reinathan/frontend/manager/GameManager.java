package com.reinathan.frontend.manager;

import com.badlogic.gdx.utils.Array;
import com.reinathan.frontend.entity.*;
import com.reinathan.frontend.factory.ZombieFactory;
import com.reinathan.frontend.grid.GridMap;

public class GameManager {

    private static GameManager instance;

    public float dt = 0f;
    public float spawnRate = 3f;

    public Array<Plant> plants = new Array<>();
    public Array<Zombie> zombies = new Array<>();
    public Array<Projectile> projectiles = new Array<>();
    public Array<Sun> suns = new Array<>();

    public GridMap grid = new GridMap();
    public int sunPoints = 50;

    private GameManager() {}

    public static GameManager getInstance() {
        if (instance == null) instance = new GameManager();
        return instance;
    }

    public void update(float dt) {
        this.dt = dt;

        for (Plant p : plants) p.update(dt);
        for (Zombie z : zombies) z.update(dt);
        for (Projectile p : projectiles) p.update(dt);
        for (Sun s : suns) s.update(dt);

        cleanup();
    }

    private void cleanup() {


        for (int i = projectiles.size - 1; i >= 0; i--) {
            if (!projectiles.get(i).active) {
                projectiles.removeIndex(i);
            }
        }


        for (int i = suns.size - 1; i >= 0; i--) {
            if (suns.get(i).collected) {
                suns.removeIndex(i);
            }
        }


        for (int i = zombies.size - 1; i >= 0; i--) {
            if (zombies.get(i).health <= 0) {
                zombies.removeIndex(i);
            }
        }


        for (int i = plants.size - 1; i >= 0; i--) {
            if (plants.get(i).health <= 0) {
                plants.removeIndex(i);
            }
        }
    }

    public void spawnProjectile(int gx, int gy) {
        Projectile p = new Projectile();
        p.x = gx * 64 + 64;
        p.y = gy * 64 + 32;
        projectiles.add(p);
    }

    public void spawnZombie() {
        zombies.add(ZombieFactory.createZombie("walker"));
    }

    public void spawnRunner() {
        zombies.add(ZombieFactory.createZombie("runner"));
    }

    public void spawnTanker() {
        zombies.add(ZombieFactory.createZombie("tanker"));
    }

    public void setSpawnRate(float r) {
        spawnRate = r;
    }

    public void spawnSun(int gx, int gy) {
        Sun s = new Sun(gx * 64 + 20, gy * 64 + 20);
        suns.add(s);
    }

}
